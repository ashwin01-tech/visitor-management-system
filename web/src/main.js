import './style.css';
import Chart from 'chart.js/auto';
import QRCode from 'qrcode';

// ==================== STATE MANAGEMENT ====================
const DEFAULT_VISITORS = [
  {
    id: 1,
    visitorId: 'VMS-0001',
    fullName: 'Arun Kumar',
    contact: '9876543210',
    email: 'arun.kumar@techcorp.com',
    address: '123, MG Road, Bangalore',
    purpose: 'Meeting',
    personToMeet: 'Mr. Rajesh (Engineering)',
    visitDate: '2026-10-08',
    checkInTime: '09:00 AM',
    checkOutTime: '11:30 AM',
    status: 'Checked-Out',
    checkInTimestamp: new Date('2026-10-08T09:00:00').getTime()
  },
  {
    id: 2,
    visitorId: 'VMS-0002',
    fullName: 'Priya Sharma',
    contact: '9876543211',
    email: 'priya.s@innovate.com',
    address: '456, Anna Nagar, Chennai',
    purpose: 'Interview',
    personToMeet: 'Ms. Kavitha (HR)',
    visitDate: '2026-10-08',
    checkInTime: '10:15 AM',
    checkOutTime: null,
    status: 'Checked-In',
    checkInTimestamp: Date.now() - 45 * 60 * 1000 // 45 minutes ago
  },
  {
    id: 3,
    visitorId: 'VMS-0003',
    fullName: 'Karthik Menon',
    contact: '9876543212',
    email: 'karthik.m@logistics.com',
    address: '789, Jubilee Hills, Hyderabad',
    purpose: 'Vendor / Delivery',
    personToMeet: 'Reception Desk',
    visitDate: '2026-10-08',
    checkInTime: null,
    checkOutTime: null,
    status: 'Pending',
    checkInTimestamp: null
  }
];

class VMSApp {
  constructor() {
    this.visitors = JSON.parse(localStorage.getItem('vms_visitors')) || DEFAULT_VISITORS;
    this.currentRole = localStorage.getItem('vms_role') || 'ADMIN';
    this.currentTheme = localStorage.getItem('vms_theme') || 'dark';
    
    this.charts = {};
    this.init();
  }

  init() {
    this.setupTheme();
    this.setupClock();
    this.setupEventListeners();
    this.setupNavigation();
    this.renderRolePermissions();
    this.updateDashboardStats();
    this.renderActiveVisitors();
    this.renderVisitorHistory();
    this.initCharts();
    this.updateFormIdPreview();
    this.renderPassPreview('VMS-0004', 'Rahul Sharma', 'TechCorp Solutions', 'Mr. Rajesh', 'Meeting');
  }

  saveVisitors() {
    localStorage.setItem('vms_visitors', JSON.stringify(this.visitors));
    this.updateDashboardStats();
    this.renderActiveVisitors();
    this.renderVisitorHistory();
    this.updateCharts();
  }

  setupTheme() {
    document.documentElement.setAttribute('data-theme', this.currentTheme);
    const themeIcon = document.getElementById('theme-icon');
    if (themeIcon) {
      themeIcon.className = this.currentTheme === 'dark' ? 'ri-moon-line' : 'ri-sun-line';
    }
  }

  toggleTheme() {
    this.currentTheme = this.currentTheme === 'dark' ? 'light' : 'dark';
    localStorage.setItem('vms_theme', this.currentTheme);
    this.setupTheme();
    this.showToast(`Switched to ${this.currentTheme} theme`, 'info');
  }

  setupClock() {
    const updateTime = () => {
      const now = new Date();
      const clockEl = document.getElementById('clock-display');
      const dateEl = document.getElementById('date-display');
      if (clockEl) clockEl.textContent = now.toLocaleTimeString();
      if (dateEl) dateEl.textContent = now.toLocaleDateString(undefined, { weekday: 'short', month: 'short', day: 'numeric', year: 'numeric' });
    };
    updateTime();
    setInterval(updateTime, 1000);

    // Live duration updater every 30 sec
    setInterval(() => this.renderActiveVisitors(), 30000);
  }

  setupNavigation() {
    const navItems = document.querySelectorAll('.nav-item');
    navItems.forEach(item => {
      item.addEventListener('click', () => {
        const targetTab = item.getAttribute('data-tab');
        this.switchTab(targetTab);
      });
    });

    document.getElementById('btn-quick-register')?.addEventListener('click', () => this.switchTab('register'));
    document.getElementById('btn-view-all-active')?.addEventListener('click', () => this.switchTab('active'));
  }

  switchTab(tabId) {
    document.querySelectorAll('.nav-item').forEach(el => el.classList.remove('active'));
    document.querySelectorAll('.tab-view').forEach(el => el.classList.remove('active'));

    const activeNav = document.querySelector(`.nav-item[data-tab="${tabId}"]`);
    const activeView = document.getElementById(`tab-${tabId}`);

    if (activeNav) activeNav.classList.add('active');
    if (activeView) activeView.classList.add('active');
  }

  setupEventListeners() {
    // Theme toggle
    document.getElementById('theme-toggle')?.addEventListener('click', () => this.toggleTheme());

    // Role Switcher
    const roleSwitcher = document.getElementById('role-switcher');
    if (roleSwitcher) {
      roleSwitcher.value = this.currentRole;
      roleSwitcher.addEventListener('change', (e) => {
        this.currentRole = e.target.value;
        localStorage.setItem('vms_role', this.currentRole);
        this.renderRolePermissions();
        this.showToast(`Switched user role to ${this.currentRole}`, 'info');
      });
    }

    // Refresh Dashboard
    document.getElementById('btn-refresh-dashboard')?.addEventListener('click', () => {
      this.updateDashboardStats();
      this.renderActiveVisitors();
      this.showToast('Dashboard data refreshed', 'success');
    });

    // Form live preview inputs
    const formInputs = ['reg-name', 'reg-address', 'reg-host', 'reg-purpose'];
    formInputs.forEach(id => {
      document.getElementById(id)?.addEventListener('input', () => this.updateLiveBadgeFromForm());
    });

    // Visitor Registration Submit
    document.getElementById('visitor-form')?.addEventListener('submit', (e) => {
      e.preventDefault();
      this.handleRegisterVisitor();
    });

    // Print Badge Preview button
    document.getElementById('btn-print-preview-pass')?.addEventListener('click', () => {
      window.print();
    });

    // Global Search
    document.getElementById('global-search')?.addEventListener('input', (e) => {
      const q = e.target.value.toLowerCase();
      this.renderVisitorHistory(q);
      this.switchTab('history');
    });

    // History Filters
    document.getElementById('history-search')?.addEventListener('input', () => this.applyHistoryFilters());
    document.getElementById('history-filter-status')?.addEventListener('change', () => this.applyHistoryFilters());
    document.getElementById('history-filter-purpose')?.addEventListener('change', () => this.applyHistoryFilters());

    // CSV Export
    document.getElementById('btn-export-csv')?.addEventListener('click', () => this.exportCSV());

    // Modal Close
    document.getElementById('modal-close-badge')?.addEventListener('click', () => this.closeModal());
    document.getElementById('modal-cancel-badge')?.addEventListener('click', () => this.closeModal());
    document.getElementById('modal-print-badge')?.addEventListener('click', () => window.print());
  }

  renderRolePermissions() {
    const isRoleAdmin = this.currentRole === 'ADMIN';
    const usersTab = document.getElementById('admin-users-tab');
    const userAvatar = document.getElementById('user-avatar');
    const userName = document.getElementById('user-name-display');
    const userRoleBadge = document.getElementById('user-role-badge');

    if (usersTab) usersTab.style.display = isRoleAdmin ? 'flex' : 'none';
    if (userAvatar) userAvatar.textContent = isRoleAdmin ? 'SA' : 'FD';
    if (userName) userName.textContent = isRoleAdmin ? 'System Administrator' : 'Front Desk Officer';
    if (userRoleBadge) userRoleBadge.textContent = isRoleAdmin ? 'ADMIN' : 'RECEPTIONIST';
  }

  updateDashboardStats() {
    const total = this.visitors.length;
    const active = this.visitors.filter(v => v.status === 'Checked-In').length;
    const pending = this.visitors.filter(v => v.status === 'Pending').length;
    const checkout = this.visitors.filter(v => v.status === 'Checked-Out').length;

    document.getElementById('stat-total').textContent = total;
    document.getElementById('stat-active').textContent = active;
    document.getElementById('stat-pending').textContent = pending;
    document.getElementById('stat-checkout').textContent = checkout;
    document.getElementById('active-count-badge').textContent = active;
    document.getElementById('active-total-label').textContent = `${active} Active Visitors Inside`;
  }

  updateFormIdPreview() {
    const nextNum = this.visitors.length + 1;
    const vmsId = `VMS-${String(nextNum).padStart(4, '0')}`;
    const el = document.getElementById('form-vms-id');
    if (el) el.textContent = `ID: ${vmsId}`;
  }

  updateLiveBadgeFromForm() {
    const nextNum = this.visitors.length + 1;
    const vmsId = `VMS-${String(nextNum).padStart(4, '0')}`;
    const name = document.getElementById('reg-name').value || 'Rahul Sharma';
    const address = document.getElementById('reg-address').value || 'TechCorp Solutions';
    const host = document.getElementById('reg-host').value || 'Mr. Rajesh';
    const purpose = document.getElementById('reg-purpose').value || 'Meeting';

    this.renderPassPreview(vmsId, name, address, host, purpose);
  }

  renderPassPreview(id, name, address, host, purpose) {
    document.getElementById('badge-vms-id').textContent = id;
    document.getElementById('badge-name').textContent = name;
    document.getElementById('badge-address').textContent = address;
    document.getElementById('badge-host').textContent = host;
    document.getElementById('badge-purpose').textContent = purpose;

    const initials = name.split(' ').map(n => n[0]).join('').substring(0, 2).toUpperCase() || 'VS';
    document.getElementById('badge-avatar').textContent = initials;

    const canvas = document.getElementById('qrcode-canvas');
    if (canvas) {
      QRCode.toCanvas(canvas, `PASS:${id}|NAME:${name}|HOST:${host}`, { width: 110, margin: 1 }, (err) => {
        if (err) console.error(err);
      });
    }
  }

  handleRegisterVisitor() {
    const nextNum = this.visitors.length + 1;
    const visitorId = `VMS-${String(nextNum).padStart(4, '0')}`;
    const fullName = document.getElementById('reg-name').value;
    const contact = document.getElementById('reg-contact').value;
    const email = document.getElementById('reg-email').value;
    const address = document.getElementById('reg-address').value || 'N/A';
    const purpose = document.getElementById('reg-purpose').value;
    const personToMeet = document.getElementById('reg-host').value;
    const status = document.getElementById('reg-status').value;

    const now = new Date();
    const checkInTime = status === 'Checked-In' ? now.toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' }) : null;
    const checkInTimestamp = status === 'Checked-In' ? Date.now() : null;

    const newVisitor = {
      id: Date.now(),
      visitorId,
      fullName,
      contact,
      email,
      address,
      purpose,
      personToMeet,
      visitDate: now.toISOString().split('T')[0],
      checkInTime,
      checkOutTime: null,
      status,
      checkInTimestamp
    };

    this.visitors.unshift(newVisitor);
    this.saveVisitors();
    this.showToast(`Registered Visitor ${visitorId} (${fullName}) successfully!`, 'success');

    // Reset form and switch tab
    document.getElementById('visitor-form').reset();
    this.updateFormIdPreview();
    this.switchTab('active');
  }

  renderActiveVisitors() {
    const activeVisitors = this.visitors.filter(v => v.status === 'Checked-In');
    
    // Dashboard table
    const dashTbody = document.getElementById('dashboard-active-tbody');
    if (dashTbody) {
      dashTbody.innerHTML = activeVisitors.length === 0 
        ? `<tr><td colspan="8" class="text-center" style="color:var(--text-muted);">No active visitors currently inside.</td></tr>`
        : activeVisitors.map(v => this.createActiveRowHtml(v)).join('');
    }

    // Main Active tab table
    const activeTbody = document.getElementById('active-visitors-tbody');
    if (activeTbody) {
      activeTbody.innerHTML = activeVisitors.length === 0
        ? `<tr><td colspan="9" class="text-center" style="color:var(--text-muted);">No active visitors currently inside.</td></tr>`
        : activeVisitors.map(v => this.createActiveRowHtml(v, true)).join('');
    }

    this.bindTableActionEvents();
  }

  createActiveRowHtml(v, full = false) {
    const elapsedMinutes = v.checkInTimestamp ? Math.floor((Date.now() - v.checkInTimestamp) / 60000) : 0;
    const hours = Math.floor(elapsedMinutes / 60);
    const mins = elapsedMinutes % 60;
    const elapsedText = hours > 0 ? `${hours}h ${mins}m` : `${mins}m`;

    return `
      <tr>
        <td><strong style="color:var(--accent-primary);">${v.visitorId}</strong></td>
        <td><strong>${v.fullName}</strong></td>
        <td>${v.contact}</td>
        ${full ? `<td>${v.personToMeet}</td>` : ''}
        <td><span class="badge badge-accent">${v.purpose}</span></td>
        ${!full ? `<td>${v.personToMeet}</td>` : ''}
        <td>${v.checkInTime || '-'}</td>
        <td><span class="badge badge-primary">${elapsedText}</span></td>
        ${full ? `<td><span class="badge badge-success"><i class="ri-checkbox-blank-circle-fill"></i> Active</span></td>` : ''}
        <td>
          <button class="btn btn-sm btn-danger btn-checkout" data-id="${v.id}">
            <i class="ri-logout-box-r-line"></i> Check-Out
          </button>
        </td>
      </tr>
    `;
  }

  renderVisitorHistory(searchQuery = '') {
    let filtered = this.visitors;
    if (searchQuery) {
      filtered = filtered.filter(v => 
        v.fullName.toLowerCase().includes(searchQuery) ||
        v.visitorId.toLowerCase().includes(searchQuery) ||
        v.contact.includes(searchQuery) ||
        v.personToMeet.toLowerCase().includes(searchQuery)
      );
    }

    const tbody = document.getElementById('history-visitors-tbody');
    if (!tbody) return;

    tbody.innerHTML = filtered.length === 0
      ? `<tr><td colspan="10" class="text-center" style="color:var(--text-muted);">No visitor records found.</td></tr>`
      : filtered.map(v => `
        <tr>
          <td><strong style="color:var(--accent-primary);">${v.visitorId}</strong></td>
          <td><strong>${v.fullName}</strong></td>
          <td>${v.contact}</td>
          <td><span class="badge badge-primary">${v.purpose}</span></td>
          <td>${v.personToMeet}</td>
          <td>${v.visitDate}</td>
          <td>${v.checkInTime || '-'}</td>
          <td>${v.checkOutTime || '-'}</td>
          <td><span class="badge ${v.status === 'Checked-In' ? 'badge-success' : v.status === 'Pending' ? 'badge-accent' : 'badge-primary'}">${v.status}</span></td>
          <td>
            ${v.status === 'Checked-In' ? `
              <button class="btn btn-sm btn-danger btn-checkout" data-id="${v.id}"><i class="ri-logout-box-r-line"></i> Check-Out</button>
            ` : v.status === 'Pending' ? `
              <button class="btn btn-sm btn-success btn-checkin" data-id="${v.id}"><i class="ri-login-box-line"></i> Check-In</button>
            ` : `
              <button class="btn btn-sm btn-secondary btn-view-badge" data-id="${v.id}"><i class="ri-qr-code-line"></i> Pass</button>
            `}
          </td>
        </tr>
      `).join('');

    this.bindTableActionEvents();
  }

  applyHistoryFilters() {
    const query = document.getElementById('history-search').value.toLowerCase();
    const status = document.getElementById('history-filter-status').value;
    const purpose = document.getElementById('history-filter-purpose').value;

    let filtered = this.visitors;
    if (query) {
      filtered = filtered.filter(v => 
        v.fullName.toLowerCase().includes(query) ||
        v.visitorId.toLowerCase().includes(query) ||
        v.contact.includes(query)
      );
    }
    if (status !== 'ALL') filtered = filtered.filter(v => v.status === status);
    if (purpose !== 'ALL') filtered = filtered.filter(v => v.purpose === purpose);

    const tbody = document.getElementById('history-visitors-tbody');
    if (tbody) {
      tbody.innerHTML = filtered.length === 0
        ? `<tr><td colspan="10" class="text-center" style="color:var(--text-muted);">No matching visitor records.</td></tr>`
        : filtered.map(v => `
          <tr>
            <td><strong style="color:var(--accent-primary);">${v.visitorId}</strong></td>
            <td><strong>${v.fullName}</strong></td>
            <td>${v.contact}</td>
            <td><span class="badge badge-primary">${v.purpose}</span></td>
            <td>${v.personToMeet}</td>
            <td>${v.visitDate}</td>
            <td>${v.checkInTime || '-'}</td>
            <td>${v.checkOutTime || '-'}</td>
            <td><span class="badge ${v.status === 'Checked-In' ? 'badge-success' : v.status === 'Pending' ? 'badge-accent' : 'badge-primary'}">${v.status}</span></td>
            <td>
              ${v.status === 'Checked-In' ? `
                <button class="btn btn-sm btn-danger btn-checkout" data-id="${v.id}"><i class="ri-logout-box-r-line"></i> Check-Out</button>
              ` : `
                <button class="btn btn-sm btn-secondary btn-view-badge" data-id="${v.id}"><i class="ri-qr-code-line"></i> Pass</button>
              `}
            </td>
          </tr>
        `).join('');

      this.bindTableActionEvents();
    }
  }

  bindTableActionEvents() {
    // Check-Out buttons
    document.querySelectorAll('.btn-checkout').forEach(btn => {
      btn.addEventListener('click', (e) => {
        const id = Number(e.currentTarget.getAttribute('data-id'));
        this.checkOutVisitor(id);
      });
    });

    // Check-In buttons (for pending)
    document.querySelectorAll('.btn-checkin').forEach(btn => {
      btn.addEventListener('click', (e) => {
        const id = Number(e.currentTarget.getAttribute('data-id'));
        this.checkInPendingVisitor(id);
      });
    });

    // View Pass buttons
    document.querySelectorAll('.btn-view-badge').forEach(btn => {
      btn.addEventListener('click', (e) => {
        const id = Number(e.currentTarget.getAttribute('data-id'));
        this.showPassModal(id);
      });
    });
  }

  checkOutVisitor(id) {
    const visitor = this.visitors.find(v => v.id === id);
    if (visitor) {
      visitor.status = 'Checked-Out';
      visitor.checkOutTime = new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' });
      this.saveVisitors();
      this.showToast(`Visitor ${visitor.fullName} (${visitor.visitorId}) checked out successfully.`, 'info');
    }
  }

  checkInPendingVisitor(id) {
    const visitor = this.visitors.find(v => v.id === id);
    if (visitor) {
      visitor.status = 'Checked-In';
      visitor.checkInTime = new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' });
      visitor.checkInTimestamp = Date.now();
      this.saveVisitors();
      this.showToast(`Visitor ${visitor.fullName} (${visitor.visitorId}) checked in successfully!`, 'success');
    }
  }

  showPassModal(id) {
    const v = this.visitors.find(item => item.id === id);
    if (!v) return;

    const modalContainer = document.getElementById('modal-badge-container');
    const initials = v.fullName.split(' ').map(n => n[0]).join('').substring(0, 2).toUpperCase() || 'VS';

    modalContainer.innerHTML = `
      <div class="visitor-pass-card" style="margin: 0 auto; max-width: 320px;">
        <div class="pass-header">
          <i class="ri-shield-user-fill"></i>
          <h4>VISITOR PASS</h4>
          <span class="pass-vms-id">${v.visitorId}</span>
        </div>
        <div class="pass-body">
          <div class="pass-avatar">${initials}</div>
          <h3 class="pass-name">${v.fullName}</h3>
          <p class="pass-company">${v.address}</p>
          <div class="pass-qr-box">
            <canvas id="modal-qrcode-canvas"></canvas>
          </div>
          <div class="pass-details-grid">
            <div>
              <span class="lbl">HOST</span>
              <span class="val">${v.personToMeet}</span>
            </div>
            <div>
              <span class="lbl">PURPOSE</span>
              <span class="val">${v.purpose}</span>
            </div>
          </div>
        </div>
        <div class="pass-footer">
          <span>Official Pass</span>
          <span class="pass-date">${v.visitDate}</span>
        </div>
      </div>
    `;

    document.getElementById('badge-modal').classList.add('open');

    const modalCanvas = document.getElementById('modal-qrcode-canvas');
    if (modalCanvas) {
      QRCode.toCanvas(modalCanvas, `PASS:${v.visitorId}|NAME:${v.fullName}|HOST:${v.personToMeet}`, { width: 110, margin: 1 });
    }
  }

  closeModal() {
    document.getElementById('badge-modal')?.classList.remove('open');
  }

  initCharts() {
    // Hourly line chart
    const ctxHourly = document.getElementById('chart-hourly')?.getContext('2d');
    if (ctxHourly) {
      this.charts.hourly = new Chart(ctxHourly, {
        type: 'line',
        data: {
          labels: ['8 AM', '9 AM', '10 AM', '11 AM', '12 PM', '1 PM', '2 PM', '3 PM', '4 PM', '5 PM'],
          datasets: [{
            label: 'Visits',
            data: [2, 8, 14, 18, 9, 6, 12, 15, 7, 3],
            borderColor: '#38bdf8',
            backgroundColor: 'rgba(56, 189, 248, 0.15)',
            fill: true,
            tension: 0.4
          }]
        },
        options: {
          responsive: true,
          maintainAspectRatio: false,
          plugins: { legend: { display: false } }
        }
      });
    }

    // Purpose doughnut chart
    const ctxPurpose = document.getElementById('chart-purpose')?.getContext('2d');
    if (ctxPurpose) {
      this.charts.purpose = new Chart(ctxPurpose, {
        type: 'doughnut',
        data: {
          labels: ['Meeting', 'Interview', 'Vendor', 'Maintenance', 'Personal'],
          datasets: [{
            data: [45, 20, 15, 10, 10],
            backgroundColor: ['#38bdf8', '#a855f7', '#10b981', '#f59e0b', '#ef4444']
          }]
        },
        options: {
          responsive: true,
          maintainAspectRatio: false,
          plugins: { legend: { position: 'bottom' } }
        }
      });
    }

    // Weekly chart
    const ctxWeekly = document.getElementById('chart-weekly')?.getContext('2d');
    if (ctxWeekly) {
      this.charts.weekly = new Chart(ctxWeekly, {
        type: 'bar',
        data: {
          labels: ['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat'],
          datasets: [{
            label: 'Total Visitors',
            data: [42, 55, 68, 50, 60, 22],
            backgroundColor: '#818cf8',
            borderRadius: 8
          }]
        },
        options: {
          responsive: true,
          maintainAspectRatio: false
        }
      });
    }

    // Peak hours chart
    const ctxPeak = document.getElementById('chart-peak')?.getContext('2d');
    if (ctxPeak) {
      this.charts.peak = new Chart(ctxPeak, {
        type: 'line',
        data: {
          labels: ['9 AM - 11 AM', '11 AM - 1 PM', '1 PM - 3 PM', '3 PM - 5 PM'],
          datasets: [{
            label: 'Peak Density',
            data: [85, 45, 60, 30],
            borderColor: '#10b981',
            tension: 0.3
          }]
        },
        options: {
          responsive: true,
          maintainAspectRatio: false
        }
      });
    }
  }

  updateCharts() {
    if (this.charts.hourly) {
      this.charts.hourly.data.datasets[0].data = [3, 9, 12, 19, 11, 8, 14, 16, 9, 4];
      this.charts.hourly.update();
    }
  }

  exportCSV() {
    let csv = 'Visitor ID,Full Name,Contact,Email,Address,Purpose,Host Person,Visit Date,Check-In,Check-Out,Status\n';
    this.visitors.forEach(v => {
      csv += `"${v.visitorId}","${v.fullName}","${v.contact}","${v.email}","${v.address}","${v.purpose}","${v.personToMeet}","${v.visitDate}","${v.checkInTime || ''}","${v.checkOutTime || ''}","${v.status}"\n`;
    });

    const blob = new Blob([csv], { type: 'text/csv;charset=utf-8;' });
    const link = document.createElement('a');
    link.href = URL.createObjectURL(blob);
    link.setAttribute('download', `VMS_Visitor_Log_${new Date().toISOString().split('T')[0]}.csv`);
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);

    this.showToast('Exported Visitor Log to CSV file', 'success');
  }

  showToast(message, type = 'info') {
    const container = document.getElementById('toast-container');
    if (!container) return;

    const toast = document.createElement('div');
    toast.className = `toast toast-${type}`;
    const iconClass = type === 'success' ? 'ri-checkbox-circle-line' : type === 'danger' ? 'ri-error-warning-line' : 'ri-information-line';
    toast.innerHTML = `<i class="${iconClass}"></i> <span>${message}</span>`;
    
    container.appendChild(toast);
    setTimeout(() => toast.remove(), 4000);
  }
}

// Initialize on DOM load
document.addEventListener('DOMContentLoaded', () => {
  window.app = new VMSApp();
});

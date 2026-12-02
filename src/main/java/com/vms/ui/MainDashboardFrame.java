    package com.vms.ui;

import com.vms.model.User;
import com.vms.service.AuthenticationService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * MainDashboardFrame - Base modern desktop dashboard window with sidebar navigation,
 * header status bar, and dynamic CardLayout view area.
 */
public class MainDashboardFrame extends JFrame {

    protected final User currentUser;
    protected final AuthenticationService authService;

    private CardLayout cardLayout;
    private JPanel contentPanel;
    private JLabel clockLabel;
    private JPanel sidebarPanel;

    // Sub-panels
    private DashboardHomePanel homePanel;
    private VisitorRegistrationFrame visitorRegPanelWrapper; // registered as panel or form component
    private CheckInFrame checkInPanel;
    private CheckOutFrame checkOutPanel;
    private CurrentVisitorsPanel currentVisitorsPanel;
    private VisitorHistoryPanel historyPanel;
    private UserManagementPanel userMgmtPanel;
    private ReportsPanel reportsPanel;

    public MainDashboardFrame(User user, AuthenticationService authService) {
        this.currentUser = user;
        this.authService = authService;
        initializeFrame();
    }

    private void initializeFrame() {
        setTitle("Visitor Management System - Dashboard [" + currentUser.getRole().toUpperCase() + "]");
        setSize(1280, 820);
        setMinimumSize(new Dimension(1024, 700));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                handleExit();
            }
        });

        // Main Layout Container
        JPanel mainContainer = new JPanel(new BorderLayout());
        mainContainer.setBackground(UIConstants.BG_MAIN);

        // Header Bar
        mainContainer.add(createHeaderPanel(), BorderLayout.NORTH);

        // Left Navigation Sidebar
        sidebarPanel = createSidebarPanel();
        mainContainer.add(sidebarPanel, BorderLayout.WEST);

        // Center Content Area (CardLayout)
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(UIConstants.BG_MAIN);

        // Instantiating sub-panels
        homePanel = new DashboardHomePanel();
        checkInPanel = new CheckInFrame();
        checkOutPanel = new CheckOutFrame();
        currentVisitorsPanel = new CurrentVisitorsPanel();
        historyPanel = new VisitorHistoryPanel();
        reportsPanel = new ReportsPanel();

        contentPanel.add(homePanel, "HOME");
        contentPanel.add(new VisitorRegistrationPanelWrapper(), "REGISTER");
        contentPanel.add(checkInPanel, "CHECK_IN");
        contentPanel.add(checkOutPanel, "CHECK_OUT");
        contentPanel.add(currentVisitorsPanel, "CURRENT");
        contentPanel.add(historyPanel, "HISTORY");
        contentPanel.add(reportsPanel, "REPORTS");

        if ("ADMIN".equalsIgnoreCase(currentUser.getRole())) {
            userMgmtPanel = new UserManagementPanel();
            contentPanel.add(userMgmtPanel, "USER_MGMT");
        }

        mainContainer.add(contentPanel, BorderLayout.CENTER);
        add(mainContainer);

        // Start live clock timer
        startClockTimer();

        // Default view
        showPanel("HOME");
    }

    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout(15, 0));
        header.setBackground(UIConstants.PRIMARY_DARK);
        header.setPreferredSize(new Dimension(1280, 65));
        header.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // Left Brand Title
        JPanel brandPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        brandPanel.setOpaque(false);

        JLabel logoLbl = new JLabel("🏢");
        logoLbl.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 24));
        logoLbl.setForeground(Color.WHITE);

        JLabel titleLbl = new JLabel("Visitor Management System");
        titleLbl.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLbl.setForeground(Color.WHITE);

        brandPanel.add(logoLbl);
        brandPanel.add(titleLbl);

        // Right Info & Actions (Clock, User info, Logout)
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 5));
        rightPanel.setOpaque(false);

        clockLabel = new JLabel();
        clockLabel.setFont(UIConstants.FONT_BODY);
        clockLabel.setForeground(new Color(200, 215, 230));

        JLabel userBadge = new JLabel(" 👤 " + currentUser.getFullName() + " (" + currentUser.getRole() + ") ");
        userBadge.setFont(UIConstants.FONT_BODY_BOLD);
        userBadge.setForeground(Color.WHITE);
        userBadge.setOpaque(true);
        userBadge.setBackground(new Color(255, 255, 255, 30));
        userBadge.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        JButton logoutBtn = UIConstants.createDangerButton("Logout");
        logoutBtn.setPreferredSize(new Dimension(85, 32));
        logoutBtn.addActionListener(e -> handleLogout());

        rightPanel.add(clockLabel);
        rightPanel.add(userBadge);
        rightPanel.add(logoutBtn);

        header.add(brandPanel, BorderLayout.WEST);
        header.add(rightPanel, BorderLayout.EAST);

        return header;
    }

    private JPanel createSidebarPanel() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(UIConstants.PRIMARY);
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        boolean isAdmin = "ADMIN".equalsIgnoreCase(currentUser.getRole());

        sidebar.add(createNavButton("📊 Dashboard", "HOME"));
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(createNavButton("📝 Register Visitor", "REGISTER"));
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(createNavButton("🔑 Check-In Visitor", "CHECK_IN"));
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(createNavButton("🚪 Check-Out Visitor", "CHECK_OUT"));
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(createNavButton("👥 Current Visitors", "CURRENT"));
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(createNavButton("📜 Visitor History", "HISTORY"));
        sidebar.add(Box.createVerticalStrut(8));

        if (isAdmin) {
            sidebar.add(createNavButton("👤 User Management", "USER_MGMT"));
            sidebar.add(Box.createVerticalStrut(8));
        }

        sidebar.add(createNavButton("📈 Analytics Reports", "REPORTS"));

        sidebar.add(Box.createVerticalGlue());

        // Footer version string inside sidebar
        JLabel versionLbl = new JLabel("VMS v1.0.0 Desktop");
        versionLbl.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        versionLbl.setForeground(new Color(180, 200, 220));
        versionLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebar.add(versionLbl);

        return sidebar;
    }

    private JButton createNavButton(String text, String cardName) {
        JButton btn = new JButton(text);
        btn.setFont(UIConstants.FONT_BODY_BOLD);
        btn.setForeground(Color.WHITE);
        btn.setBackground(UIConstants.PRIMARY);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setMaximumSize(new Dimension(200, 42));
        btn.setPreferredSize(new Dimension(200, 42));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(UIConstants.PRIMARY_LIGHT);
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(UIConstants.PRIMARY);
            }
        });

        btn.addActionListener(e -> showPanel(cardName));
        return btn;
    }

    public void showPanel(String cardName) {
        cardLayout.show(contentPanel, cardName);

        // Auto-refresh target view on tab switch
        if ("HOME".equals(cardName) && homePanel != null) homePanel.refreshData();
        else if ("CURRENT".equals(cardName) && currentVisitorsPanel != null) currentVisitorsPanel.refreshData();
        else if ("HISTORY".equals(cardName) && historyPanel != null) historyPanel.refreshData();
        else if ("REPORTS".equals(cardName) && reportsPanel != null) reportsPanel.refreshData();
        else if ("USER_MGMT".equals(cardName) && userMgmtPanel != null) userMgmtPanel.refreshData();
    }

    private void startClockTimer() {
        Timer timer = new Timer(1000, e -> {
            LocalDateTime now = LocalDateTime.now();
            clockLabel.setText(now.format(DateTimeFormatter.ofPattern("EEE, dd MMM yyyy HH:mm:ss")));
        });
        timer.start();
    }

    private void handleLogout() {
        int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to log out?", "Logout Confirmation", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            authService.logout();
            dispose();
            new LoginFrame().setVisible(true);
        }
    }

    private void handleExit() {
        int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to exit the system?", "Confirm Exit", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    /**
     * Inner wrapper panel to display visitor registration form inside the dashboard layout smoothly.
     */
    private class VisitorRegistrationPanelWrapper extends JPanel {
        public VisitorRegistrationPanelWrapper() {
            setLayout(new BorderLayout());
            setBackground(UIConstants.BG_MAIN);
            setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

            // Embed standalone frame content as panel component
            VisitorRegistrationFrame regFrame = new VisitorRegistrationFrame();
            add(regFrame.getContentPane(), BorderLayout.CENTER);
        }
    }
}

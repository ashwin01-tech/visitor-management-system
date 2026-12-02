# Visitor Management System (VMS Pro)

A desktop and web-based **Visitor Management System** built with **Java 21 (Swing GUI)**, **SQLite (JDBC)**, and a **Vite + JavaScript** web companion dashboard. It digitizes visitor registration, check-in/check-out tracking, role-based access control, and audit reporting.

---

## Project Overview

Traditional paper-based visitor logbooks are prone to illegible entries, data tampering, privacy leaks, and lack real-time occupancy visibility. **VMS Pro** replaces manual registers with a structured, database-backed system featuring:

- **Java Desktop Application (`src/`)**: A layered OOP application (Model, DAO, Service, UI, Util) built with Java Swing and embedded SQLite.
- **Web Companion Dashboard (`web/`)**: A modern browser interface powered by Vite, Chart.js, and QRCode for analytics and digital visitor pass previews.

---

## Main Features

- **Role-Based Access Control (RBAC)**: Separate interfaces and permissions for **Admin** and **Receptionist** roles, plus a self-service **Visitor** registration view.
- **Automated Sequential IDs**: Automatically generates unique visitor IDs in the format `VMS-XXXX`.
- **Visitor Registration & Validation**: Validates names, 10-digit contact numbers, and email addresses using regular expressions.
- **Check-In & Check-Out Management**: Records entry/exit timestamps, enforces valid state transitions, and tracks visit status (`Pending`, `Checked-In`, `Checked-Out`, `Rejected`).
- **Live Active Visitors Tracking**: Displays all visitors currently inside the facility with quick check-out actions.
- **Visitor History & Search**: Multi-field keyword search across visitor IDs, names, contacts, hosts, and statuses.
- **Reports & CSV Export**: Generates visit statistics and exports visitor logs to `.csv` files.
- **Staff User Management**: Allows administrators to add, update, and remove staff accounts.
- **Web Companion Features**: Interactive analytics charts (`Chart.js`) and dynamic QR code visitor pass generation (`qrcode`).

---

## Technologies Used

### Backend & Desktop Application
- **Language**: Java 21 (JDK 21)
- **GUI Framework**: Java Swing / AWT
- **Database**: SQLite 3 (via `org.xerial:sqlite-jdbc` `3.43.0.0`)
- **Build Tool**: Apache Maven (`maven-compiler-plugin`, `maven-jar-plugin`, `exec-maven-plugin`, `maven-shade-plugin`)

### Web Frontend (`web/`)
- **Build Tool**: Vite (`^8.3.0`)
- **Languages**: HTML5, CSS3, JavaScript (ES Modules)
- **Libraries**: Chart.js (`^4.5.1`), QRCode (`^1.5.4`)

---

## Project Folder Structure

```text
VISITOR MANAGEMENT SYSTEM/
├── docs/
│   └── PROJECT_DOCUMENTATION.md       # Detailed project documentation
├── src/
│   └── main/
│       └── java/
│           └── com/vms/
│               ├── Main.java          # Desktop application entry point
│               ├── dao/               # Data Access Objects (UserDAO, VisitorDAO)
│               ├── database/          # SQLite connection & schema initializer
│               ├── model/             # OOP entities & interfaces (User, Admin, Receptionist, Visitor)
│               ├── service/           # Business logic (AuthenticationService, UserService, VisitorService)
│               ├── ui/                # Swing frames & panels (LoginFrame, Dashboards, Reports, etc.)
│               └── util/              # Helpers (IDGenerator, ValidationUtil)
├── web/
│   ├── public/                        # Static web assets
│   ├── src/                           # Frontend JS, CSS, and assets
│   ├── index.html                     # Web dashboard entry page
│   └── package.json                   # Frontend dependencies & scripts
├── pom.xml                            # Maven project configuration
├── run.bat                            # Windows launcher for backend + frontend
├── .gitignore                         # Git ignore rules
└── README.md                          # Project README
```

---

## Installation Instructions

### Prerequisites
- **Java Development Kit (JDK) 21** or higher
- **Apache Maven 3.9+**
- **Node.js 18+** and **npm** (for the web dashboard)

### 1. Clone the Repository
```bash
git clone https://github.com/ashwin01-tech/visitor-management-system.git
cd visitor-management-system
```

### 2. Build the Java Desktop Application
```bash
mvn package -DskipTests
```
This builds the executable fat JAR at `target/visitor-management-system-1.0-SNAPSHOT.jar`.

### 3. Install Web Frontend Dependencies
```bash
cd web
npm install
cd ..
```

---

## How to Run the Application

### Option A: Using the Windows Launcher (`run.bat`)
Double-click `run.bat` or run it from Command Prompt:
```bat
run.bat
```
This builds the JAR if missing, installs npm dependencies if missing, launches both the Java Swing application and Vite dev server, and stops both cleanly when you press any key.

### Option B: Run Manually

**1. Run the Java Desktop App:**
```bash
java -jar target/visitor-management-system-1.0-SNAPSHOT.jar
```
*(Or using Maven: `mvn exec:java`)*

**2. Run the Web Dashboard:**
```bash
cd web
npm run dev
```
Then open the local URL printed by Vite (typically `http://localhost:5173`).

> **Local Demonstration Credentials (for local testing only):** On first launch, `DatabaseInitializer` automatically creates `visitor_management.db` with local demonstration accounts (`admin` / `admin123` for Admin and `receptionist` / `reception123` for Receptionist) and sample visitor records. These credentials are intended solely for local development and demonstration.

---

## Screenshots

*Screenshots of the Login screen, Admin Dashboard, Receptionist Dashboard, Visitor Registration, Active Visitors, and Web Analytics can be added here.*

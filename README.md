# Visitor Management System

A **Java Swing desktop application** backed by an embedded **SQLite (JDBC)** database for managing visitor registration, check-in/check-out tracking, staff user management, and CSV audit exports.

The repository also includes a `web/` folder containing a **standalone browser prototype** built with Vite and JavaScript (`localStorage`) for UI exploration.

---

## Project Overview

Traditional paper visitor logbooks are hard to search, offer no real-time occupancy visibility, and expose previous visitors' details. This project digitizes front-desk visitor tracking through two separate parts:

1. **Main Desktop Application (`src/`) — Java Swing + SQLite:**  
   The primary, database-backed application built in Java 21 using a layered architecture (`model`, `dao`, `database`, `service`, `ui`, `util`). All visitor and staff records are persisted locally in `visitor_management.db` via SQLite JDBC.
2. **Standalone Web Prototype (`web/`) — Vite + `localStorage`:**  
   An independent browser-based UI prototype using `localStorage`, `Chart.js`, and `qrcode`. **It is not connected to the Java backend or the SQLite database** and operates solely on in-browser storage.

---

## Main Features (Java Desktop Application)

- **Role-Based Access Control (RBAC):** Separate login flows and dashboards for **Admin** and **Receptionist** roles, plus direct **Visitor** registration access from the login screen.
- **Automated Sequential IDs:** Generates unique visitor IDs in the format `VMS-XXXX` (`IDGenerator`).
- **Input Validation:** Validates names, 10-digit phone numbers (with optional `+91` or `0` prefix), emails, usernames, and passwords (`ValidationUtil`).
- **Check-In & Check-Out Management:** Updates visitor status (`Pending`, `Approved`, `Checked-In`, `Checked-Out`, `Rejected`) with entry/exit timestamps.
- **Current Visitors View:** Lists all visitors currently `Checked-In`.
- **Visitor History & Search:** Searches across visitor ID, name, contact, purpose, host, status, and visit date.
- **Staff User Management (Admin):** Add, update, and delete user accounts with duplicate-username checks.
- **Reports & CSV Export (Admin):** Displays summary counts and exports visitor records to `.csv` files (`VisitorService.exportToCSV`).

---

## Technologies Used

### Main Desktop Application (`src/`)
- **Language:** Java 21 (JDK 21)
- **GUI:** Java Swing / AWT
- **Database:** SQLite 3 (`org.xerial:sqlite-jdbc` `3.43.0.0`)
- **Build & Packaging:** Apache Maven (`maven-compiler-plugin`, `maven-jar-plugin`, `exec-maven-plugin`, `maven-shade-plugin`)
- **Testing:** JUnit 5 (`org.junit.jupiter:junit-jupiter`)

### Standalone Web Prototype (`web/`)
- **Build Tool:** Vite (`^8.3.0`)
- **Languages:** HTML5, CSS3, JavaScript (ES Modules)
- **Libraries:** Chart.js (`^4.5.1`), QRCode (`^1.5.4`)
- **Storage:** Browser `localStorage` only (no backend connection)

---

## Project Folder Structure

```text
VISITOR MANAGEMENT SYSTEM/
├── docs/
│   └── PROJECT_DOCUMENTATION.md       # Project documentation
├── src/
│   ├── main/java/com/vms/
│   │   ├── Main.java                  # Desktop application entry point
│   │   ├── dao/                       # Data Access Objects (UserDAO, VisitorDAO)
│   │   ├── database/                  # SQLite connection & schema initializer
│   │   ├── model/                     # Entities & interfaces (User, Admin, Receptionist, Visitor)
│   │   ├── service/                   # Business logic (AuthenticationService, UserService, VisitorService)
│   │   ├── ui/                        # Swing frames & panels (LoginFrame, Dashboards, Reports, etc.)
│   │   └── util/                      # Helpers (IDGenerator, ValidationUtil)
│   └── test/java/com/vms/             # JUnit 5 unit tests
├── web/                               # Standalone browser prototype (localStorage only)
│   ├── public/
│   ├── src/
│   ├── index.html
│   └── package.json
├── pom.xml                            # Maven configuration
├── run.bat                            # Windows launcher script
├── .gitignore                         # Git ignore rules
└── README.md                          # Project README
```

---

## Setup & Installation Instructions

### Prerequisites
- **Java Development Kit (JDK) 21** or higher
- **Apache Maven 3.9+**
- **Node.js 18+** and **npm** *(optional, only needed if running the standalone `web/` prototype)*

### 1. Clone the Repository
```bash
git clone https://github.com/ashwin01-tech/visitor-management-system.git
cd visitor-management-system
```

### 2. Run Unit Tests
```bash
mvn test
```

### 3. Build the Desktop Application
```bash
mvn package
```
This produces the executable fat JAR at `target/visitor-management-system-1.0-SNAPSHOT.jar`.

### 4. Install Web Prototype Dependencies *(Optional)*
```bash
cd web
npm install
cd ..
```

---

## How to Run

### Run the Java Swing Desktop Application (Main App)
```bash
java -jar target/visitor-management-system-1.0-SNAPSHOT.jar
```
*(Or via Maven: `mvn exec:java`)*

> **Local Demonstration Credentials (for local testing only):** On first launch, `DatabaseInitializer` creates `visitor_management.db` locally with demonstration accounts (`admin` / `admin123` for `ADMIN` and `receptionist` / `reception123` for `RECEPTIONIST`) and sample visitor records. These are intended solely for local development and demonstration.

### Run the Standalone Web Prototype *(Optional)*
```bash
cd web
npm run dev
```
Open the local URL printed by Vite (typically `http://localhost:5173`). Remember that changes made in the web UI are saved only to browser `localStorage`, not to `visitor_management.db`.

### Windows Combined Launcher
On Windows, `run.bat` builds the JAR if missing, installs `web/` dependencies if missing, and starts both the Java desktop app and the Vite dev server together.

---

## Screenshots

> *Screenshots have not been added yet. Add captures of the following screens here after running the application locally:*
> - Login Screen (`LoginFrame`)
> - Admin Dashboard (`AdminDashboard`)
> - Receptionist Dashboard (`ReceptionistDashboard`)
> - Visitor Registration & Current Visitors Panels
> - Standalone Web Prototype (`web/`)

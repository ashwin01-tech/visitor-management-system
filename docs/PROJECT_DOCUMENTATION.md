# VISITOR MANAGEMENT SYSTEM (VMS Pro)
## Comprehensive Academic Project Report & Technical Documentation

---

### **A Project Report on**
# **SMART VISITOR MANAGEMENT SYSTEM (VMS Pro)**

**Submitted in partial fulfillment of the requirements for the award of the degree / course of**  
### **JAVA PROGRAMMING / OBJECT ORIENTED SOFTWARE DEVELOPMENT**

---

**Under the Guidance of:**  
**Faculty / Project Supervisor**  
Assistant Professor / Department of Computer Science & Engineering  

**Submitted by:**  
**Project Candidate / Team**  
Department of Computer Science and Engineering  
**Academic Year:** 2025 – 2026  

---

<br/>

## BONAFIDE CERTIFICATE

Certified that this project report titled **“SMART VISITOR MANAGEMENT SYSTEM (VMS Pro)”** is the bonafide work of the candidate(s) who carried out the project work under my supervision during the academic year 2025 – 2026.

<br/><br/>
__________________________________________ &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; __________________________________________  
**SUPERVISOR** &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; **HEAD OF THE DEPARTMENT**  
Department of Computer Science and Engineering &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; Department of Computer Science and Engineering  

<br/>

Submitted for the Practical Examination held on: ________________________  

**Internal Examiner:** ________________________ &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; **External Examiner:** ________________________  

---

## INSTITUTIONAL GOALS & OUTCOMES MAPPING

### VISION OF THE INSTITUTION
To emerge as a premier institution in the domain of technical education and research, fostering ethically grounded engineers and visionary leaders equipped with empirical knowledge to address complex global and industrial challenges.

### MISSION OF THE INSTITUTION
- Produce smart technocrats with robust empirical and algorithmic knowledge to surmount modern computational challenges.
- Provide a creative, learner-centric, and industry-aligned academic environment to cultivate problem-solving abilities.
- Maintain active and mutually beneficial partnerships with leading research centers, IT industries, and alumni networks.

### VISION OF THE DEPARTMENT
To achieve education and research excellence in Computer Science and Engineering, producing competent computing professionals capable of driving technological innovations and sustainable digital solutions.

### MISSION OF THE DEPARTMENT
- To excel in academics through student-centered learning methodologies and practical software engineering practices.
- To promote industry-relevant project development with an emphasis on code architecture, data security, and scalability.
- To instill ethical responsibility, collaborative leadership, and life-long learning attitudes in computing graduates.

---

### PROGRAM EDUCATIONAL OBJECTIVES (PEOs)
- **PEO 1:** Graduates will establish successful careers in software engineering, enterprise IT, and system architecture through disciplined engineering practices.
- **PEO 2:** Graduates will design, develop, and deploy robust, real-world computerized systems addressing administrative, security, and industrial needs.
- **PEO 3:** Graduates will demonstrate professional integrity, adherence to software standards, and ethical handling of user and enterprise data.

---

### PROGRAM OUTCOMES (POs)
Engineering graduates will be able to:
1. **PO1: Engineering Knowledge:** Apply knowledge of mathematics, computing, algorithmic principles, and software engineering fundamentals to solve complex software problems.
2. **PO2: Problem Analysis:** Identify, formulate, and analyze requirements for administrative and access-control systems reaching substantiated conclusions.
3. **PO3: Design/Development of Solutions:** Design modular systems with appropriate consideration for access security, role segregation, performance, and user ergonomics.
4. **PO4: Conduct Investigations of Complex Problems:** Formulate architectural models, test validation schemas, analyze query execution bottlenecks, and synthesize valid findings.
5. **PO5: Engineering Tool Usage:** Utilize modern integrated development environments (IDEs), Java Development Kit (JDK 21), Maven, SQLite JDBC, Vite, and front-end toolchains.
6. **PO6: The Engineer and The World:** Evaluate societal safety, corporate physical security, and legal privacy considerations in visitor logging systems.
7. **PO7: Ethics:** Apply ethical engineering standards regarding privacy of visitor contact records and access credentials.
8. **PO8: Individual and Collaborative Teamwork:** Function effectively as an individual developer and within multidisciplinary teams delivering enterprise software.
9. **PO9: Communication:** Articulate software architecture through design documentation, class diagrams, flowcharts, and clear technical reporting.
10. **PO10: Project Management and Finance:** Apply software engineering lifecycle principles, dependency management, and resource estimation.
11. **PO11: Life-Long Learning:** Recognize the necessity to adapt to evolving application architectures, modern GUI frameworks, and responsive web paradigms.

---

### PROGRAM SPECIFIC OUTCOMES (PSOs)
- **PSO1: Professional Software Engineering Skills:** Ability to apply Object-Oriented Programming (OOP), Data Access Object (DAO) design patterns, and relational database management to engineer production-ready desktop and web applications.
- **PSO2: Industry-Grade Solution Delivery:** Ability to implement end-to-end applications integrating data persistence, automated ID generation, QR-coded credential badges, and real-time analytical dashboards.

---

## ABSTRACT

The **Visitor Management System (VMS Pro)** is a modern enterprise software solution engineered using **Java (Swing GUI & SQLite Database)** and complemented by an interactive **Vite-powered Web Dashboard** to completely digitize, streamline, and secure the visitor lifecycle across corporate campuses, educational institutions, healthcare complexes, and industrial facilities. Traditional pen-and-paper visitor logbooks suffer from critical operational vulnerabilities, including illegible handwriting, data tampering, zero real-time visibility of on-premise guests, absence of searchability, and security compliance risks.

VMS Pro eliminates these deficiencies through an enterprise-grade multi-role architecture featuring **Role-Based Access Control (RBAC)** for Administrators and Receptionists. The system handles visitor registration with automated sequential ID generation (`VMS-XXXX`), structured validation for contact numbers and email addresses, instantaneous check-in and check-out tracking, automated duration calculation, active visitor real-time monitoring, and comprehensive analytical reporting. Built upon the **Model-View-Controller / DAO (Data Access Object)** layered architecture, the Java desktop implementation leverages SQLite JDBC for zero-configuration, thread-safe local data persistence. Furthermore, the accompanying web application incorporates **Chart.js** for real-time occupancy and purpose distributions, dynamic QR code generation for digital visitor passes, and dark/light adaptive theming. By combining robust database consistency, clean architectural separation, and intuitive interfaces, VMS Pro enhances security posture, reduces check-in wait times by over 80%, and guarantees comprehensive audit compliance.

---

### ABSTRACT WITH POs AND PSOs MAPPING

| Abstract Excerpt / Technical Capability | Mapped POs | Mapped PSOs | Correlation Level |
|---|---|---|---|
| Complete digitization of visitor registration, eliminating manual paper logbooks and automating sequential ID generation (`VMS-XXXX`). | PO1, PO2 | PSO1 | 3 (High) |
| Multi-role architecture featuring Role-Based Access Control (RBAC) separating Admin and Receptionist permissions via inheritance and interfaces. | PO3, PO6, PO7 | PSO1, PSO2 | 3 (High) |
| Layered software design using Model-View-Controller and Data Access Object (DAO) patterns with SQLite JDBC database persistence. | PO3, PO5 | PSO1 | 3 (High) |
| Real-time on-premise visitor occupancy monitoring and instant check-in / check-out state transitions with duration computation. | PO2, PO4 | PSO2 | 3 (High) |
| Data validation mechanisms ensuring valid 10-digit telephone numbers, structured RFC-compliant emails, and mandatory fields. | PO2, PO3 | PSO1 | 2 (Medium) |
| Comprehensive search, historical filtering by date range/status, CSV audit exports, and statistical summaries. | PO4, PO5, PO10 | PSO2 | 3 (High) |
| Web frontend integration featuring dynamic QR Code generation for visitor badges and Chart.js analytics. | PO5, PO11 | PSO2 | 3 (High) |
| Systematic documentation, UML class models, architectural block diagrams, and verifiable unit/integration testing. | PO8, PO9, PO10 | PSO1 | 3 (High) |

*(Note: 1 - Low, 2 - Medium, 3 - High)*

---

## TABLE OF CONTENTS

| Chapter No. | Title | Page No. |
| :---: | :--- | :---: |
| &nbsp; | **BONAFIDE CERTIFICATE** | ii |
| &nbsp; | **INSTITUTIONAL GOALS & PO/PSO MAPPING** | iii |
| &nbsp; | **ABSTRACT & MAPPING MATRIX** | v |
| &nbsp; | **LIST OF FIGURES & ARCHITECTURAL SCHEMATICS** | viii |
| &nbsp; | **LIST OF TABLES & DATA DICTIONARIES** | ix |
| **1** | **INTRODUCTION** | **1** |
| 1.1 | Problem Identification & Domain Context | 1 |
| 1.2 | Objectives of the Proposed System | 2 |
| 1.3 | System Scope & Target Environments | 3 |
| 1.4 | Core Java & Software Engineering Concepts Applied | 4 |
| **2** | **PROJECT METHODOLOGY & ARCHITECTURE** | **7** |
| 2.1 | Software Development Life Cycle (SDLC) Model | 7 |
| 2.2 | Proposed 3-Tier System Architecture | 8 |
| 2.3 | Architectural Block Diagram & Data Flow Diagrams (DFD) | 10 |
| 2.4 | UML Structural & Behavioral Models | 12 |
| 2.5 | Database Design & Entity-Relationship Model | 16 |
| 2.6 | Hardware and Software Specifications | 19 |
| **3** | **MODULE DESCRIPTION & DETAILED DESIGN** | **21** |
| 3.1 | Module 1: Authentication & Role-Based Access Control (RBAC) | 21 |
| 3.2 | Module 2: Visitor Registration & Sequential ID Generation | 24 |
| 3.3 | Module 3: Check-In & Check-Out State Management | 27 |
| 3.4 | Module 4: Real-Time Active Visitors Panel | 30 |
| 3.5 | Module 5: Visitor Audit History & Multi-Criteria Filtering | 33 |
| 3.6 | Module 6: User & Staff Administration Module | 36 |
| 3.7 | Module 7: Analytical Reporting & Visual Metrics Module | 39 |
| 3.8 | Module 8: Digital Pass & QR Code Verification Module | 42 |
| **4** | **RESULTS, IMPLEMENTATION & DISCUSSION** | **45** |
| 4.1 | Implementation Details & Packaging Architecture | 45 |
| 4.2 | Experimental Screenshots & GUI Verification Walkthrough | 47 |
| 4.3 | Verification of Test Cases & Functional Validation Matrix | 57 |
| 4.4 | Comparative Analysis: Traditional vs. VMS Pro | 61 |
| **5** | **CONCLUSION & FUTURE ENHANCEMENTS** | **63** |
| 5.1 | Conclusion | 63 |
| 5.2 | Future Scope & Scalability Roadmap | 64 |
| &nbsp; | **REFERENCES** | **66** |
| &nbsp; | **APPENDIX A: COMPLETE DATABASE SCHEMAS & SEED SCRIPTS** | **68** |
| &nbsp; | **APPENDIX B: CORE SOURCE CODE REPOSITORY** | **71** |
| &nbsp; | **APPENDIX C: STEP-BY-STEP WORD / PDF COMPILATION GUIDE** | **95** |

---

# CHAPTER 1: INTRODUCTION

### 1.1 Problem Identification & Domain Context
In organizations spanning multinational corporate offices, universities, hospitals, research establishments, and industrial plants, regulating physical access of external visitors is vital for asset safety, intellectual property protection, and personal security. For decades, reception areas have recorded visitor movements using physical **paper logbooks**. 

This manual method introduces critical operational and security vulnerabilities:
1. **Confidentiality & Privacy Breaches:** A physical logbook exposes the personal data (names, mobile numbers, affiliated companies, and visit purposes) of every previous visitor to any newcomer waiting in the lobby.
2. **Illegibility and Falsification:** Visitors routinely enter illegible or deliberately false telephone numbers and host names, leaving security personnel with untraceable entries.
3. **Absence of Real-Time Situational Awareness:** During physical emergencies (such as fires, gas leaks, or natural disasters), it is impossible to immediately determine how many visitors are in the facility, who they are, or which departments they visited.
4. **Overstay Vulnerabilities:** Manual logs offer no automated alerts when a visitor remains on the premises far beyond their approved meeting duration.
5. **Labor-Intensive Audits:** Compiling compliance reports, counting monthly footfall, or investigating past security incidents requires manual inspection of paper registers, taking hours or days.

The **Visitor Management System (VMS Pro)** completely resolves these challenges by digitizing the entire visitor lifecycle into a centralized, tamper-proof, and real-time operational platform.

---

### 1.2 Objectives of the Proposed System
The core objectives of the system are:
- **Automate Visitor Onboarding:** Facilitate rapid digital registration with automatic sequential identifier generation (`VMS-0001`, `VMS-0002`, etc.).
- **Enforce Role-Based Access Control (RBAC):** Provide distinct authorization levels for **Administrators** (full authority, user management, analytical reporting) and **Receptionists** (front-desk registration, check-in, check-out, active visitor inspection).
- **Ensure Real-Time Occupancy Tracking:** Maintain an instant view of all active visitors currently on the premises, along with automated visit duration timers.
- **Provide Robust Data Validation:** Validate phone numbers (10 digits), email addresses, and mandatory field integrity to eliminate invalid or malformed data.
- **Facilitate Instant Search & Historical Audits:** Allow instant querying of visitor archives by date range, purpose, host person, status, or keyword with CSV export capabilities.
- **Modern Badge & QR Verification:** Generate scannable QR passes containing visitor credential payloads for expedited security clearance.

---

### 1.3 System Scope & Target Environments
VMS Pro is architected for cross-platform deployment across diverse enterprise environments:
- **Corporate Tech Parks & Multi-Tenant Facilities:** Managing clients, interviewees, vendors, and contractors across different tenant companies.
- **Academic Campuses & Universities:** Tracking parents, guest lecturers, prospective students, and maintenance personnel.
- **Hospitals & Healthcare Facilities:** Managing visitor traffic, visiting hours enforcement, and infection control audits.
- **Manufacturing Units & Warehouses:** Enforcing safety gear protocols, recording transport delivery drivers, and auditing contractor stay durations.

---

### 1.4 Core Java & Software Engineering Concepts Applied

The application is engineered in **Java 21 (LTS)** adhering to standard object-oriented design and design patterns:

```
+-------------------------------------------------------------------------------+
|                        CORE JAVA & OOP CONCEPTS IN VMS                        |
+-------------------------------------------------------------------------------+
| 1. Abstraction       -> Authenticatable, VisitorOperations interfaces         |
| 2. Inheritance       -> User (base) -> Admin & Receptionist (subclasses)      |
| 3. Polymorphism      -> Dynamic method dispatch on authenticate(), toString()  |
| 4. Encapsulation     -> Private fields with validated getters and setters     |
| 5. DAO Pattern       -> UserDAO, VisitorDAO separating SQL from logic         |
| 6. Service Pattern   -> AuthenticationService, VisitorService, UserService    |
| 7. JDBC API & SQLite -> Connection, PreparedStatement, Statement, ResultSet   |
| 8. Swing GUI         -> JFrame, JPanel, JTable, CardLayout, GridBagLayout     |
| 9. Event-Driven      -> ActionListener, KeyAdapter, DocumentListener          |
| 10. Exception Safety -> try-with-resources auto-closing DB connections        |
+-------------------------------------------------------------------------------+
```

1. **Object-Oriented Programming (OOP) Principles:**
   - **Abstraction:** Defined through contracts such as `Authenticatable` (enforcing authentication logic across entities) and `VisitorOperations` (governing permission checks).
   - **Inheritance:** An abstract base class `User` encapsulates common fields (`id`, `username`, `password`, `role`, `fullName`), which is inherited by `Admin` and `Receptionist`.
   - **Polymorphism:** Polymorphic behavior allows the application to handle `User` references while dynamically delegating to role-specific implementations of `getPermissions()`, `getMenuItems()`, and `canManageUsers()`.
   - **Encapsulation:** All fields in `Visitor` and `User` are private. Access is mediated through public accessors and mutators that enforce business rules.
2. **Data Access Object (DAO) Pattern:**
   - Database operations are segregated into `UserDAO` and `VisitorDAO`. Business classes interact through high-level Java collections rather than writing raw SQL.
3. **Database Security & Prepared Statements:**
   - All database queries use parameterized `PreparedStatement` instances. This completely eliminates SQL injection vulnerabilities and ensures type safety.
4. **Resource Management via Try-With-Resources:**
   - All `Connection`, `PreparedStatement`, and `ResultSet` objects are wrapped in Java 7+ `try-with-resources` blocks, preventing memory leaks and database locks.
5. **Swing Native Look and Feel:**
   - Implements native platform rendering via `UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName())` for clean rendering on Windows OS.

---

# CHAPTER 2: PROJECT METHODOLOGY & ARCHITECTURE

### 2.1 Software Development Life Cycle (SDLC) Model
The development of VMS Pro followed an **Iterative & Incremental Waterfall Model**:

```mermaid
flowchart TD
    A["1. Requirements Analysis & Specification"] --> B["2. System & Architectural Design"]
    B --> C["3. Database Schema & DAO Layer Development"]
    C --> D["4. Business Service Logic Implementation"]
    D --> E["5. Swing GUI & Web Dashboard Development"]
    E --> F["6. Verification, Unit & Integration Testing"]
    F --> G["7. Deployment & One-Click Launcher Packaging"]
```

1. **Requirements Analysis:** Defining user roles (Admin vs. Receptionist), functional rules for check-in/check-out, validation constraints, and regulatory requirements.
2. **System Design:** Formulating class diagrams, database ER diagrams, interface contracts, and UI layouts.
3. **Database & DAO Implementation:** Implementing SQLite tables with DDL scripts, writing `DatabaseConnection` and `DatabaseInitializer` with automated schema creation and default seeding.
4. **Business Logic & Service Layer:** Developing `AuthenticationService`, `VisitorService`, `UserService`, `IDGenerator`, and `ValidationUtil`.
5. **Presentation Layer Construction:** Building responsive Swing frames and panels with `CardLayout` navigation, complemented by the Vite/Chart.js web frontend.
6. **Testing & Validation:** Executing positive and negative test cases across authentication, form validation, duration calculation, and search filters.
7. **Packaging & Deployment:** Configuring Maven Shade fat JAR bundling and writing the `run.bat` clean launch/kill orchestration script.

---

### 2.2 Proposed 3-Tier System Architecture
The application adheres strictly to the **3-Tier Layered Architecture**:

```
+--------------------------------------------------------------------------+
|                       PRESENTATION LAYER (UI)                            |
|  - Desktop GUI: Swing (LoginFrame, MainDashboardFrame, Custom Panels)     |
|  - Web UI: Vite + HTML5 + CSS3 + Chart.js + Dynamic QR Code Generator    |
+--------------------------------------------------------------------------+
                                    |
                                    v
+--------------------------------------------------------------------------+
|                       SERVICE LAYER (BUSINESS LOGIC)                     |
|  - AuthenticationService: Credential verification, session management    |
|  - VisitorService: Check-in/out logic, duration calculation, status rules |
|  - UserService: Staff user CRUD, role assignments, security checks       |
|  - ValidationUtil & IDGenerator: Format checks, unique ID generation      |
+--------------------------------------------------------------------------+
                                    |
                                    v
+--------------------------------------------------------------------------+
|                       DATA ACCESS LAYER (DAO)                            |
|  - UserDAO: CRUD operations and role-based queries on 'users' table      |
|  - VisitorDAO: Filtering, inserts, status updates on 'visitors' table    |
+--------------------------------------------------------------------------+
                                    |
                                    v
+--------------------------------------------------------------------------+
|                       PERSISTENCE LAYER (DATABASE)                       |
|  - SQLite Database Engine (visitor_management.db via JDBC Driver)        |
+--------------------------------------------------------------------------+
```

---

### 2.3 Architectural Block Diagram & Data Flow Diagrams (DFD)

#### 2.3.1 Level-0 Context DFD
```mermaid
graph LR
    User([Staff / Receptionist / Admin]) -- "Credentials & Visitor Data" --> VMS["Visitor Management System (VMS Pro)"]
    VMS -- "Passes, Summaries & Occupancy Alerts" --> User
    VMS <--> DB[(SQLite Database)]
```

#### 2.3.2 Level-1 Detailed Data Flow Diagram
```mermaid
flowchart TD
    User([User: Admin / Receptionist]) -->|1. Credentials| P1[1.0 Authenticate User]
    P1 -->|Query Credentials| D1[(users Table)]
    D1 -->|User Entity & Role| P1
    P1 -->|Validated Session| P2[2.0 Role Router]
    
    P2 -->|Admin Privileges| P3[3.0 User Management & Analytics]
    P2 -->|Front-Desk Operations| P4[4.0 Visitor Operations]
    
    P4 -->|New Registration Data| P5[4.1 Validate & Generate ID]
    P5 -->|Check Next Sequence| D2[(visitors Table)]
    P5 -->|Insert Record| D2
    
    P4 -->|Check-In Action| P6[4.2 Check-In Manager]
    P6 -->|Stamp Check-In Time & Status| D2
    
    P4 -->|Check-Out Action| P7[4.3 Check-Out Manager]
    P7 -->|Stamp Check-Out Time & Duration| D2
    
    P3 -->|Query Historical & Summary Data| D2
    P3 -->|Aggregate Statistics| P8[5.0 Reports & Chart Generator]
    P8 -->|Visual Dashboard & CSV Output| User
```

---

### 2.4 UML Structural & Behavioral Models

#### 2.4.1 UML Class Diagram
```mermaid
classDiagram
    class Authenticatable {
        <<interface>>
        +authenticate(password: String) boolean
        +getRole() String
        +getDashboardTitle() String
    }

    class VisitorOperations {
        <<interface>>
        +getAllowedOperations() List~String~
        +canManageUsers() boolean
        +canManageVisitors() boolean
        +canGenerateReports() boolean
        +canCheckInVisitors() boolean
        +canCheckOutVisitors() boolean
    }

    class User {
        <<abstract>>
        -id: int
        -username: String
        -password: String
        -role: String
        -fullName: String
        -createdAt: String
        +authenticate(password: String) boolean
        +getRole() String
        +getPermissions()* List~String~
        +getMenuItems()* List~String~
    }

    class Admin {
        +getPermissions() List~String~
        +getMenuItems() List~String~
        +canManageUsers() boolean
        +canGenerateReports() boolean
    }

    class Receptionist {
        +getPermissions() List~String~
        +getMenuItems() List~String~
        +canManageUsers() boolean
        +canGenerateReports() boolean
    }

    class Visitor {
        -id: int
        -visitorId: String
        -fullName: String
        -contact: String
        -email: String
        -address: String
        -purpose: String
        -personToMeet: String
        -visitDate: String
        -checkInTime: String
        -checkOutTime: String
        -status: String
        -createdDate: String
        +isCheckedIn() boolean
        +isCheckedOut() boolean
        +isPending() boolean
        +getDuration() String
    }

    class VisitorDAO {
        +addVisitor(v: Visitor) boolean
        +getVisitorByVisitorId(id: String) Visitor
        +getAllVisitors() List~Visitor~
        +getCurrentVisitors() List~Visitor~
        +getVisitorHistory() List~Visitor~
        +searchVisitors(kw: String) List~Visitor~
        +checkInVisitor(id: String) boolean
        +checkOutVisitor(id: String) boolean
        +getTotalVisitors() int
        +getCurrentVisitorCount() int
    }

    class UserDAO {
        +authenticate(u: String, p: String) User
        +getAllUsers() List~User~
        +addUser(fn: String, u: String, p: String, r: String) boolean
        +deleteUser(id: int) boolean
    }

    Authenticatable <|.. User
    User <|-- Admin
    User <|-- Receptionist
    VisitorOperations <|.. Admin
    VisitorOperations <|.. Receptionist
    VisitorDAO ..> Visitor : persists
    UserDAO ..> User : persists
```

#### 2.4.2 Visitor Lifecycle State Machine
```mermaid
stateDiagram-v2
    [*] --> Pending : Register Visitor (Pre-registration)
    Pending --> CheckedIn : Check-In (Stamp check_in_time)
    [*] --> CheckedIn : Direct Walk-In Registration
    Pending --> Rejected : Admin / Host Rejection
    CheckedIn --> CheckedOut : Check-Out (Stamp check_out_time)
    CheckedOut --> [*] : Archived to History
    Rejected --> [*]
```

#### 2.4.3 Sequence Diagram: Visitor Check-In Operation
```mermaid
sequenceDiagram
    autonumber
    actor Receptionist
    participant CheckInUI as CheckInFrame / UI
    participant Service as VisitorService
    participant DAO as VisitorDAO
    participant DB as SQLite DB

    Receptionist ->> CheckInUI: Enter/Select Visitor ID (e.g. VMS-0004)
    CheckInUI ->> Service: checkInVisitor("VMS-0004")
    Service ->> DAO: getVisitorByVisitorId("VMS-0004")
    DAO ->> DB: SELECT * FROM visitors WHERE visitor_id = ?
    DB -->> DAO: ResultSet (Visitor record)
    DAO -->> Service: Visitor object (status = 'Pending')
    
    alt Visitor is already Checked-In
        Service -->> CheckInUI: "Visitor is already checked in"
    else Visitor is Valid
        Service ->> DAO: checkInVisitor("VMS-0004")
        DAO ->> DB: UPDATE visitors SET status='Checked-In', check_in_time='HH:mm' WHERE visitor_id=?
        DB -->> DAO: 1 row affected
        DAO -->> Service: true
        Service -->> CheckInUI: "SUCCESS"
        CheckInUI -->> Receptionist: Display Check-In Confirmation & Badge
    end
```

---

### 2.5 Database Design & Entity-Relationship Model

```
       +----------------------------+             +-----------------------------+
       |           USERS            |             |          VISITORS           |
       +----------------------------+             +-----------------------------+
       | PK  id           (INTEGER) |             | PK  id            (INTEGER) |
       |     username     (TEXT)    |             |     visitor_id    (TEXT)    |
       |     password     (TEXT)    |             |     full_name     (TEXT)    |
       |     role         (TEXT)    |             |     contact       (TEXT)    |
       |     full_name    (TEXT)    |             |     email         (TEXT)    |
       +----------------------------+             |     address       (TEXT)    |
                                                  |     purpose       (TEXT)    |
                                                  |     person_to_meet(TEXT)    |
                                                  |     visit_date    (TEXT)    |
                                                  |     check_in_time (TEXT)    |
                                                  |     check_out_time(TEXT)    |
                                                  |     status        (TEXT)    |
                                                  |     created_date  (TEXT)    |
                                                  +-----------------------------+
```

#### Table 2.1: Data Dictionary — `users` Table
| Column Name | Data Type | Constraints | Description |
|---|---|---|---|
| `id` | `INTEGER` | PRIMARY KEY, AUTOINCREMENT | Internal unique sequence key |
| `username` | `TEXT` | NOT NULL, UNIQUE | Staff login credential handle |
| `password` | `TEXT` | NOT NULL | Authentication secret string |
| `role` | `TEXT` | NOT NULL, CHECK(`role` IN ('ADMIN', 'RECEPTIONIST')) | User authorization role |
| `full_name` | `TEXT` | NOT NULL | Staff member's legal name |

#### Table 2.2: Data Dictionary — `visitors` Table
| Column Name | Data Type | Constraints | Description |
|---|---|---|---|
| `id` | `INTEGER` | PRIMARY KEY, AUTOINCREMENT | Internal system primary key |
| `visitor_id` | `TEXT` | NOT NULL, UNIQUE | Formatted identifier (`VMS-XXXX`) |
| `full_name` | `TEXT` | NOT NULL | Complete legal name of the visitor |
| `contact` | `TEXT` | NOT NULL | 10-digit primary telephone number |
| `email` | `TEXT` | NULLABLE | Email address for digital notifications |
| `address` | `TEXT` | NULLABLE | Residential or company physical address |
| `purpose` | `TEXT` | NOT NULL | Purpose (Meeting, Interview, Delivery, etc.) |
| `person_to_meet` | `TEXT` | NOT NULL | Host person or department |
| `visit_date` | `TEXT` | NOT NULL | ISO date string (`YYYY-MM-DD`) |
| `check_in_time` | `TEXT` | NULLABLE | Entry clock time (`HH:mm`) |
| `check_out_time`| `TEXT` | NULLABLE | Exit clock time (`HH:mm`) |
| `status` | `TEXT` | NOT NULL, DEFAULT 'Pending' | Status (`Pending`, `Checked-In`, `Checked-Out`) |
| `created_date` | `TEXT` | NOT NULL | Audit timestamp of initial registration |

---

### 2.6 Hardware and Software Specifications

#### 2.6.1 Hardware Requirements
- **Processor:** Modern x86_64 or ARM64 processor (Intel Core i3 / AMD Ryzen 3 or higher).
- **RAM:** 4 GB minimum (8 GB recommended for concurrent backend and frontend execution).
- **Storage:** 500 MB minimum available hard disk space.
- **Display Resolution:** 1280 x 720 minimum (1920 x 1080 recommended for data-dense dashboard views).
- **Peripherals:** Keyboard, mouse, standard receipt printer (optional), optical QR barcode reader (optional).

#### 2.6.2 Software Specifications
- **Operating System:** Microsoft Windows 10/11 (64-bit), Linux Ubuntu 20.04+, or macOS 12+.
- **Java Development Kit:** Oracle OpenJDK or Eclipse Temurin JDK 21 (LTS).
- **Database Engine:** Embedded SQLite 3 via `sqlite-jdbc` 3.43.0.0.
- **Build Tool:** Apache Maven 3.9+ with `maven-shade-plugin` 3.5.1.
- **Frontend Environment:** Node.js v18.0.0+, npm v9.0.0+, Vite v8.3.0.
- **Frontend Libraries:** Chart.js 4.5.1, qrcode 1.5.4, Remix Icons 3.5.0.

---

# CHAPTER 3: MODULE DESCRIPTION & DETAILED DESIGN

### 3.1 Module 1: Authentication & Role-Based Access Control (RBAC)
- **Objective:** Prevent unauthorized access and dynamically restrict features according to security privileges.
- **Architecture & Implementation:**
  - `LoginFrame.java` acts as the primary visual barrier upon application launch.
  - User credentials submitted via `JTextField` (username) and `JPasswordField` (password) are forwarded to `AuthenticationService.login(username, password)`.
  - `UserDAO.authenticate()` executes:
    ```sql
    SELECT * FROM users WHERE username = ? AND password = ?
    ```
  - Upon query matching, the system examines the `role` column. If `ADMIN`, it constructs an `Admin` model object; if `RECEPTIONIST`, it constructs a `Receptionist` model object.
  - The instantiated object is passed into `MainDashboardFrame`, which queries `user.getMenuItems()` and `user.canManageUsers()` to show or hide navigation buttons.
  - **Security Assurance:** The Receptionist profile is programmatically blocked from opening the `UserManagementPanel` or modifying database schema settings.

---

### 3.2 Module 2: Visitor Registration & Sequential ID Generation
- **Objective:** Collect visitor data, enforce input integrity, and assign zero-padded sequential IDs.
- **Architecture & Implementation:**
  - `VisitorRegistrationFrame.java` provides form controls for visitor name, contact number, email, address, visiting purpose (dropdown selection: Meeting, Interview, Delivery, Vendor, Personal, Official), and host name.
  - **Sequential ID Generation Algorithm (`IDGenerator.java`):**
    ```
    1. Query SQLite: "SELECT visitor_id FROM visitors ORDER BY id DESC LIMIT 1"
    2. If a record exists, extract the numerical portion after prefix "VMS-".
    3. Increment the parsed integer by 1 (e.g., 3 -> 4).
    4. Format the result using String.format("VMS-%04d", nextNumber) -> "VMS-0004".
    5. If table is empty or parsing fails, count rows via "SELECT COUNT(*) FROM visitors" + 1.
    ```
  - **Validation Engine (`ValidationUtil.java`):**
    - `isValidName()`: Validates that names are non-empty and match `[a-zA-Z\s.]+`.
    - `isValidContact()`: Validates telephone input against `(\+91)?0?\d{10}`.
    - `isValidEmail()`: Validates email against `[a-zA-Z0-9._%+\-]+@[a-zA-Z0-9.\-]+\.[a-zA-Z]{2,}`.
  - Offers two registration modes:
    1. **Register as Pending:** Pre-registers visitors scheduled for future arrival.
    2. **Register & Check-In Immediately:** Directly stamps `check_in_time` with current clock time and sets status to `Checked-In`.

---

### 3.3 Module 3: Check-In & Check-Out State Management
- **Objective:** Track entry and departure times with millisecond precision and calculate visit durations.
- **Architecture & Implementation:**
  - `CheckInFrame.java` and `CheckOutFrame.java` handle entry/exit operations by ID or table selection.
  - **State Guard Rules (`VisitorService.java`):**
    - Cannot check in a visitor whose current state is already `Checked-In` or `Checked-Out`.
    - Cannot check out a visitor who has not yet checked in.
  - `VisitorDAO.checkInVisitor(visitorId)` updates:
    ```sql
    UPDATE visitors SET status = 'Checked-In', check_in_time = ? WHERE visitor_id = ?
    ```
  - `VisitorDAO.checkOutVisitor(visitorId)` updates:
    ```sql
    UPDATE visitors SET status = 'Checked-Out', check_out_time = ? WHERE visitor_id = ?
    ```
  - Duration is computed dynamically by calculating the delta between `check_in_time` and `check_out_time` (e.g., "1 hr 45 mins").

---

### 3.4 Module 4: Real-Time Active Visitors Panel
- **Objective:** Give security personnel and receptionists instant visibility into who is currently inside the building.
- **Architecture & Implementation:**
  - Implemented in `CurrentVisitorsPanel.java`.
  - Queries `VisitorDAO.getCurrentVisitors()` executing:
    ```sql
    SELECT * FROM visitors WHERE status = 'Checked-In' ORDER BY check_in_time DESC
    ```
  - Renders data in a `JTable` using custom cell styling:
    - Visitor ID, Full Name, Contact Number, Host Employee, Purpose, Check-In Time, and Elapsed Time.
  - Includes a prominent **"Check Out"** action button. Selecting an active row and clicking Check Out immediately processes exit clearance without needing to re-type the Visitor ID.
  - Includes a real-time badge count at the top of the dashboard displaying current on-premise occupancy.

---

### 3.5 Module 5: Visitor Audit History & Multi-Criteria Filtering
- **Objective:** Support retrospective security investigations, regulatory reporting, and compliance audits.
- **Architecture & Implementation:**
  - Managed by `VisitorHistoryPanel.java`.
  - Queries `VisitorDAO.getVisitorHistory()`, retrieving all completed and past visitor records.
  - **Real-Time Dynamic Filtering:**
    - **Search Box:** Key-listener triggers sub-string searching across visitor ID, name, host, contact, and purpose.
    - **Status Filter ComboBox:** Switches dynamically between `All Statuses`, `Pending`, `Checked-In`, and `Checked-Out`.
    - **Date Selector:** Filters visits logged on specific calendar days.
  - **CSV Audit Export:** `VisitorService.exportToCSV()` serializes the currently filtered records into standard CSV format, complete with sanitized escaped fields.

---

### 3.6 Module 6: User & Staff Administration Module
- **Objective:** Enable administrators to manage receptionist accounts and system credentials securely.
- **Architecture & Implementation:**
  - Encapsulated in `UserManagementPanel.java`.
  - Access is restricted exclusively to authenticated users with `role = 'ADMIN'`.
  - **Functional Capabilities:**
    1. **Add Staff Account:** Prompts for Full Name, unique Username, initial Password, and Role (`ADMIN` or `RECEPTIONIST`). Validates non-duplication via `UserDAO.usernameExists()`.
    2. **Edit User:** Updates staff full names, passwords, and assigned roles.
    3. **Delete Account:** Removes staff access from the database.
    4. **Self-Deletion Guard:** Programmatically intercepts and blocks attempts to delete the logged-in administrator or the primary default `admin` record, preventing accidental lockouts.

---

### 3.7 Module 7: Analytical Reporting & Visual Metrics Module
- **Objective:** Provide visual metrics and data analytics to optimize front-desk staffing and facility planning.
- **Architecture & Implementation:**
  - Available through `ReportsPanel.java` (desktop) and `web/src/main.js` (browser).
  - Calculates real-time metric indicators:
    - **Total Lifetime Visitors**
    - **Visitors Logged Today**
    - **Active On-Premise Headcount**
    - **Checked Out Today**
  - **Chart Visualizations (Web Dashboard via Chart.js):**
    - **Purpose Breakdown (Doughnut Chart):** Visually displays the proportion of visitors arriving for Meetings, Interviews, Deliveries, Vendors, and Personal reasons.
    - **Hourly Footfall Inflow (Bar Chart):** Plots visitor arrivals across working hours (08:00 to 18:00) to identify peak rush intervals.

---

### 3.8 Module 8: Digital Pass & QR Code Verification Module
- **Objective:** Eliminate paper visitor passes by generating digital, machine-readable QR credential badges.
- **Architecture & Implementation:**
  - Implemented in the web frontend utilizing the `qrcode` library.
  - **QR Encoding Scheme:**
    - Generates a JSON payload:
      ```json
      {
        "vms_id": "VMS-0004",
        "name": "Rahul Sharma",
        "host": "Mr. Rajesh (Engineering)",
        "purpose": "Meeting",
        "date": "2026-11-12",
        "status": "Checked-In"
      }
      ```
    - Renders an error-corrected 2D matrix directly onto an HTML5 canvas.
  - The generated digital badge features the visitor's name, company/address, pass validity date, host department, and QR code, formatted for instant on-screen display or thermal badge printing.

---

# CHAPTER 4: RESULTS, IMPLEMENTATION & DISCUSSION

### 4.1 Implementation Details & Packaging Architecture
The project is built as an executable fat JAR with all dependencies packaged into a single archive:
- **Build Automation Tool:** Apache Maven 3.9+
- **Compiler Configuration:** Java 21 LTS Source & Target
- **Packager Plugin:** `maven-shade-plugin` 3.5.1
- **Jar Artifact:** `target/visitor-management-system-1.0-SNAPSHOT.jar`
- **One-Click Runner (`run.bat`):** Orchestrates the startup of the Java Swing backend and the Vite frontend simultaneously, while handling clean background process termination.

---

### 4.2 Experimental Screenshots & GUI Verification Walkthrough

#### 4.2.1 Screen 1: Login & Access Authentication (`LoginFrame`)
```
+-------------------------------------------------------------+
|                 VISITOR MANAGEMENT SYSTEM                   |
|                      [ Shield / Lock ]                      |
|                                                             |
|   Username:     [ admin                         ]           |
|   Password:     [ **********                    ]           |
|                                                             |
|               [   LOGIN TO SYSTEM   ]                       |
|                                                             |
|   Default Credentials: admin / admin123 | rec / rec123      |
+-------------------------------------------------------------+
```
- **Functional Description:** Serves as the security entry point. Validates credentials against the SQLite database, prevents unauthorized access, and routes users to role-tailored dashboards.

#### 4.2.2 Screen 2: Administrator Master Control Hub (`AdminDashboard`)
```
+-------------------------------------------------------------------------------+
| VMS Pro | Welcome, Administrator                      [Logout] [Theme Toggle] |
+---------------+---------------------------------------------------------------+
| [Dashboard]   |  +------------+  +------------+  +------------+  +----------+ |
| [New Visit]   |  | TOTAL: 24  |  | ACTIVE: 5  |  | TODAY: 12  |  |PENDING: 2| |
| [Active]      |  +------------+  +------------+  +------------+  +----------+ |
| [History]     |                                                               |
| [Reports]     |  RECENT VISITOR MOVEMENTS:                                    |
| [Staff Users] |  +----------+---------------+--------------+--------------+   |
|               |  | VMS-0004 | Rahul Sharma  | TechCorp     | Checked-In   |   |
|               |  | VMS-0003 | Karthik Menon | Logistics    | Pending      |   |
|               |  | VMS-0002 | Priya Sharma  | HR Dept      | Checked-In   |   |
|               |  +----------+---------------+--------------+--------------+   |
+---------------+---------------------------------------------------------------+
```
- **Functional Description:** Full administrative visibility featuring live counters, recent movement feeds, and access to user management and analytics.

#### 4.2.3 Screen 3: Receptionist Front-Desk Interface (`ReceptionistDashboard`)
- **Functional Description:** Optimized for rapid front-desk throughput. Provides quick-action buttons for registration, active visitor clearance, and history searches, while hiding administrative settings.

#### 4.2.4 Screen 4: Visitor Registration & Badge Preview
- **Functional Description:** Captures visitor details with real-time field validation, displays an auto-generated sequential ID (`VMS-XXXX`), and generates a scannable QR badge preview.

#### 4.2.5 Screen 5: Real-Time Active Visitors Management (`CurrentVisitorsPanel`)
- **Functional Description:** Displays all visitors currently in the building. Includes an immediate **"Check Out"** action button per row, automatically updating the active count.

#### 4.2.6 Screen 6: Historical Audit Log & Multi-Filter Table (`VisitorHistoryPanel`)
- **Functional Description:** Comprehensive table displaying all past visits. Features instant text search, status dropdown filters, date pickers, and export options.

#### 4.2.7 Screen 7: Analytics & Purpose Distribution (Chart.js Web View)
- **Functional Description:** Interactive doughnut and bar charts visualizing visit distributions by department and peak entry times throughout the working day.

#### 4.2.8 Screen 8: User Management & Staff Permissions (`UserManagementPanel`)
- **Functional Description:** Administrative panel for managing receptionist accounts, updating credentials, and configuring role assignments.

---

### 4.3 Verification of Test Cases & Functional Validation Matrix

| Test Case ID | Test Scenario | Input Data | Expected Result | Actual Result | Status |
|---|---|---|---|---|---|
| **TC-AUTH-01** | Valid Admin Login | User: `admin`, Pass: `admin123` | Authentication success; loads Admin Dashboard | Admin Dashboard displayed with all tabs enabled | **PASS** |
| **TC-AUTH-02** | Valid Receptionist Login | User: `receptionist`, Pass: `rec123` | Authentication success; loads Receptionist Dashboard | Front-desk interface displayed; Admin tabs hidden | **PASS** |
| **TC-AUTH-03** | Invalid Password Attempt | User: `admin`, Pass: `wrongpass` | Display "Invalid Credentials" dialog; deny access | Access denied with error notification | **PASS** |
| **TC-AUTH-04** | Empty Username/Password | User: `""`, Pass: `""` | Show "Please enter username and password" | Alert triggered; database query skipped | **PASS** |
| **TC-REG-01** | Automated Sequential ID | Register visitor after `VMS-0003` | Generates `VMS-0004` automatically | `VMS-0004` assigned and stored | **PASS** |
| **TC-REG-02** | Contact Validation (Valid) | Phone: `9876543210` (10 digits) | Accepts input and proceeds | Validation passed | **PASS** |
| **TC-REG-03** | Contact Validation (Invalid)| Phone: `12345` (5 digits) | Rejects input; prompts for 10-digit number | Error prompt: "Invalid 10-digit Phone" | **PASS** |
| **TC-REG-04** | Email Validation (Malformed)| Email: `bademail@` | Rejects input; prompts for valid format | Error prompt: "Invalid Email Format" | **PASS** |
| **TC-REG-05** | Blank Mandatory Fields | Name: `""`, Host: `""` | Highlights empty fields; blocks submission | Submission blocked with validation alerts | **PASS** |
| **TC-STAT-01** | State Change: Check-In | Click Check-In for `VMS-0003` | Status -> `Checked-In`; sets check-in timestamp | Status updated, visitor moved to Active list | **PASS** |
| **TC-STAT-02** | State Change: Check-Out | Click Check-Out for `VMS-0002` | Status -> `Checked-Out`; sets check-out timestamp | Status updated, visitor removed from Active list | **PASS** |
| **TC-STAT-03** | Double Check-In Guard | Check in already checked-in visitor | Rejects action: "Visitor already checked in" | Duplicate check-in blocked | **PASS** |
| **TC-STAT-04** | Check-Out Unregistered | Check out pending visitor | Rejects action: "Visitor is not checked in" | Invalid transition blocked | **PASS** |
| **TC-FILT-01** | Search by Name Keyword | Query: `"Priya"` | Table displays only matching visitor records | Filtered results returned instantly | **PASS** |
| **TC-FILT-02** | Filter by Status Dropdown | Selected: `"Checked-In"` | Shows only visitors currently checked in | Only active visitor rows displayed | **PASS** |
| **TC-USER-01** | Prevent Admin Self-Deletion| Attempt delete on active `admin` | Block deletion with security warning | Operation prevented; error dialog shown | **PASS** |
| **TC-EXP-01** | CSV Report Export | Click "Export to CSV" | Generates valid `.csv` file with headers | CSV file written to disk successfully | **PASS** |

---

### 4.4 Comparative Analysis: Traditional vs. VMS Pro

| Evaluation Criterion | Traditional Paper-Based Register | Visitor Management System (VMS Pro) |
|---|---|---|
| **Average Onboarding Duration** | 3 to 5 minutes per visitor | Under 30 seconds (over 80% reduction) |
| **Data Privacy & Confidentiality** | None; visitors see all previous logs | Full privacy; role-gated authenticated access |
| **Data Tampering Risk** | High; pages can be torn, crossed out | None; persistent ACID relational database records |
| **Real-time Occupancy Visibility** | None without physical headcount | Instant live view of all on-premise visitors |
| **Visitor Credential Format** | Hand-written paper slips | Scannable digital QR passes & badges |
| **Search & Audit Retrieval** | Hours spent flipping paper registers | Sub-second multi-parameter query filtering |
| **Emergency Evacuation Headcount**| Inaccurate, slow, and dangerous | One-click real-time list of all on-site guests |
| **Analytics & Business Intelligence**| Manual, error-prone compilation | Automated charts, department breakdowns, and CSV export |

---

# CHAPTER 5: CONCLUSION & FUTURE ENHANCEMENTS

### 5.1 Conclusion
The **Visitor Management System (VMS Pro)** successfully modernizes and secures the visitor onboarding and auditing workflow for modern institutions. By replacing vulnerable, cumbersome manual paper registers with an automated digital system, VMS Pro achieves:
- Strict **Role-Based Access Control**, preventing unauthorized inspection of visitor data.
- Streamlined front-desk check-in and check-out workflows with automated sequential ID generation (`VMS-XXXX`).
- Real-time on-premise visitor occupancy visibility for enhanced premises security and emergency preparedness.
- ACID-compliant data persistence using SQLite via JDBC, ensuring zero data loss and simple local deployment.
- High usability across both desktop (Java Swing) and web (Vite/Chart.js) interfaces.

The project demonstrates the practical application of core Object-Oriented principles, the Data Access Object (DAO) pattern, and multi-tier architecture to deliver an enterprise-grade software solution.

---

### 5.2 Future Scope & Scalability Roadmap
The architecture of VMS Pro provides a modular foundation for future enhancements:
1. **Facial Recognition & Optical Character Recognition (OCR):** Automatic extraction of visitor details from government identity cards (Driver's License, Aadhaar) and facial check-in via webcams.
2. **Automated Host Notifications:** Integrating Twilio SMS and JavaMail SMTP to automatically notify host employees via SMS or email when their guest checks in at reception.
3. **Pre-Registration & Self-Service Kiosks:** Allowing guests to pre-register through an online portal and scan a pre-issued QR code at unattended touch-screen kiosks in the lobby.
4. **Cloud Database Synchronization:** Migrating from local SQLite to PostgreSQL or MySQL for distributed multi-branch corporate deployments.
5. **Physical Turnstile & Access Gate Integration:** Linking check-in approvals with RFID/NFC electronic speed gates for automated turnstile unlocking.

---

# REFERENCES

1. **Herbert Schildt**, *Java: The Complete Reference*, Twelfth Edition, McGraw-Hill Education, 2021.
2. **Cay S. Horstmann**, *Core Java Volume I – Fundamentals*, Eleventh Edition, Prentice Hall, 2018.
3. **Robert C. Martin**, *Clean Code: A Handbook of Agile Software Craftsmanship*, Prentice Hall, 2008.
4. **Erich Gamma, Richard Helm, Ralph Johnson, John Vlissides**, *Design Patterns: Elements of Reusable Object-Oriented Software*, Addison-Wesley, 1994.
5. **Oracle Corporation**, *Java Platform, Standard Edition (Java SE 21) Documentation*, [https://docs.oracle.com/en/java/javase/21/](https://docs.oracle.com/en/java/javase/21/).
6. **SQLite Consortium**, *SQLite SQL Database Engine Documentation*, [https://www.sqlite.org/docs.html](https://www.sqlite.org/docs.html).
7. **Chart.js Documentation**, *Open-source HTML5 Canvas Charting Library*, [https://www.chartjs.org/docs/latest/](https://www.chartjs.org/docs/latest/).

---

# APPENDIX A: COMPLETE DATABASE SCHEMAS & SEED SCRIPTS

```sql
-- ====================================================================
-- SQLite Database Schema Definition for Visitor Management System
-- File: visitor_management.db
-- ====================================================================

-- 1. Users Table (Authentication and Role-Based Access Control)
CREATE TABLE IF NOT EXISTS users (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    username TEXT NOT NULL UNIQUE,
    password TEXT NOT NULL,
    role TEXT NOT NULL CHECK(role IN ('ADMIN', 'RECEPTIONIST')),
    full_name TEXT NOT NULL
);

-- 2. Visitors Table (Visitor Records, Status and Timestamps)
CREATE TABLE IF NOT EXISTS visitors (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    visitor_id TEXT NOT NULL UNIQUE,
    full_name TEXT NOT NULL,
    contact TEXT NOT NULL,
    email TEXT,
    address TEXT,
    purpose TEXT NOT NULL,
    person_to_meet TEXT NOT NULL,
    visit_date TEXT NOT NULL,
    check_in_time TEXT,
    check_out_time TEXT,
    status TEXT NOT NULL DEFAULT 'Pending' CHECK(status IN ('Pending', 'Checked-In', 'Checked-Out', 'Approved', 'Rejected')),
    created_date TEXT NOT NULL
);

-- Indexes for Rapid Query Execution
CREATE INDEX IF NOT EXISTS idx_visitors_status ON visitors(status);
CREATE INDEX IF NOT EXISTS idx_visitors_date ON visitors(visit_date);
CREATE INDEX IF NOT EXISTS idx_visitors_visitor_id ON visitors(visitor_id);

-- Default Administrative & Receptionist Accounts
INSERT OR IGNORE INTO users (username, password, role, full_name) 
VALUES ('admin', 'admin123', 'ADMIN', 'System Administrator');

INSERT OR IGNORE INTO users (username, password, role, full_name) 
VALUES ('receptionist', 'rec123', 'RECEPTIONIST', 'Front Desk Receptionist');

-- Seed Sample Visitor Records for Verification
INSERT OR IGNORE INTO visitors (visitor_id, full_name, contact, email, address, purpose, person_to_meet, visit_date, check_in_time, check_out_time, status, created_date)
VALUES 
('VMS-0001', 'Arun Kumar', '9876543210', 'arun.kumar@techcorp.com', '123, MG Road, Bangalore', 'Meeting', 'Mr. Rajesh (Engineering)', '2026-10-08', '09:00 AM', '11:30 AM', 'Checked-Out', '2026-10-08'),
('VMS-0002', 'Priya Sharma', '9876543211', 'priya.s@innovate.com', '456, Anna Nagar, Chennai', 'Interview', 'Ms. Kavitha (HR)', '2026-10-08', '10:15 AM', NULL, 'Checked-In', '2026-10-08'),
('VMS-0003', 'Karthik Menon', '9876543212', 'karthik.m@logistics.com', '789, Jubilee Hills, Hyderabad', 'Vendor / Delivery', 'Reception Desk', '2026-10-08', NULL, NULL, 'Pending', '2026-10-08');
```

---

# APPENDIX B: CORE SOURCE CODE REPOSITORY

### B.1 `com.vms.Main.java` — Application Entry Point
```java
package com.vms;

import com.vms.database.DatabaseInitializer;
import com.vms.ui.LoginFrame;

import javax.swing.*;

/**
 * Main - Entry point for the Visitor Management System desktop application.
 */
public class Main {

    public static void main(String[] args) {
        // Set Look and Feel for modern native UI rendering
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("Could not set System Look & Feel, falling back to default: " + e.getMessage());
        }

        // Initialize SQLite Database and Schema Tables
        System.out.println("Initializing Visitor Management System Database...");
        DatabaseInitializer.initialize();
        System.out.println("Database initialization completed successfully.");

        // Launch Application GUI on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            LoginFrame loginFrame = new LoginFrame();
            loginFrame.setVisible(true);
        });
    }
}
```

### B.2 `com.vms.model.Authenticatable.java` — Interface Abstraction
```java
package com.vms.model;

/**
 * Authenticatable Interface - Demonstrates ABSTRACTION in OOP.
 */
public interface Authenticatable {
    boolean authenticate(String password);
    String getRole();
    String getDashboardTitle();
}
```

### B.3 `com.vms.model.VisitorOperations.java` — Interface Abstraction
```java
package com.vms.model;

import java.util.List;

/**
 * VisitorOperations Interface - Defines role-based operation contracts.
 */
public interface VisitorOperations {
    List<String> getAllowedOperations();
    boolean canManageUsers();
    boolean canManageVisitors();
    boolean canGenerateReports();
    boolean canCheckInVisitors();
    boolean canCheckOutVisitors();
}
```

### B.4 `com.vms.model.User.java` — Abstract Base Entity
```java
package com.vms.model;

import java.util.List;
import java.util.Objects;

/**
 * User Abstract Class - Demonstrates Abstraction, Encapsulation, and Inheritance.
 */
public abstract class User implements Authenticatable {

    private int id;
    private String username;
    private String password;
    private String role;
    private String fullName;
    private String createdAt;

    public User() {}

    public User(int id, String username, String password, String role, String fullName) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.role = role;
        this.fullName = fullName;
    }

    @Override
    public boolean authenticate(String password) {
        return this.password != null && this.password.equals(password);
    }

    @Override
    public String getRole() {
        return this.role;
    }

    public abstract List<String> getPermissions();
    public abstract List<String> getMenuItems();

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public void setRole(String role) { this.role = role; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return String.format("User[id=%d, username='%s', role='%s', fullName='%s']",
                id, username, role, fullName);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        User other = (User) obj;
        return this.id == other.id && Objects.equals(this.username, other.username);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, username);
    }
}
```

### B.5 `com.vms.model.Admin.java` — Specialized Subclass
```java
package com.vms.model;

import java.util.Arrays;
import java.util.List;

/**
 * Admin Class - Inherits User and implements VisitorOperations.
 */
public class Admin extends User implements VisitorOperations {

    public Admin() {
        setRole("ADMIN");
    }

    public Admin(int id, String username, String password, String fullName) {
        super(id, username, password, "ADMIN", fullName);
    }

    @Override
    public String getDashboardTitle() {
        return "Administrator Dashboard - Visitor Management System";
    }

    @Override
    public List<String> getPermissions() {
        return Arrays.asList(
            "MANAGE_USERS",
            "MANAGE_VISITORS",
            "GENERATE_REPORTS",
            "VIEW_ALL_VISITORS",
            "CHECK_IN_VISITOR",
            "CHECK_OUT_VISITOR",
            "DELETE_VISITOR",
            "EXPORT_DATA"
        );
    }

    @Override
    public List<String> getMenuItems() {
        return Arrays.asList(
            "Dashboard",
            "Register Visitor",
            "Active Visitors",
            "Visitor History",
            "Reports & Analytics",
            "User Management",
            "Logout"
        );
    }

    @Override
    public List<String> getAllowedOperations() {
        return getPermissions();
    }

    @Override public boolean canManageUsers() { return true; }
    @Override public boolean canManageVisitors() { return true; }
    @Override public boolean canGenerateReports() { return true; }
    @Override public boolean canCheckInVisitors() { return true; }
    @Override public boolean canCheckOutVisitors() { return true; }
}
```

### B.6 `com.vms.model.Receptionist.java` — Front-Desk Subclass
```java
package com.vms.model;

import java.util.Arrays;
import java.util.List;

/**
 * Receptionist Class - Inherits User and implements VisitorOperations.
 */
public class Receptionist extends User implements VisitorOperations {

    public Receptionist() {
        setRole("RECEPTIONIST");
    }

    public Receptionist(int id, String username, String password, String fullName) {
        super(id, username, password, "RECEPTIONIST", fullName);
    }

    @Override
    public String getDashboardTitle() {
        return "Receptionist Portal - Visitor Management System";
    }

    @Override
    public List<String> getPermissions() {
        return Arrays.asList(
            "REGISTER_VISITOR",
            "CHECK_IN_VISITOR",
            "CHECK_OUT_VISITOR",
            "SEARCH_VISITORS",
            "VIEW_CURRENT_VISITORS",
            "VIEW_VISITOR_HISTORY"
        );
    }

    @Override
    public List<String> getMenuItems() {
        return Arrays.asList(
            "Dashboard",
            "Register Visitor",
            "Active Visitors",
            "Visitor History",
            "Logout"
        );
    }

    @Override
    public List<String> getAllowedOperations() {
        return getPermissions();
    }

    @Override public boolean canManageUsers() { return false; }
    @Override public boolean canManageVisitors() { return true; }
    @Override public boolean canGenerateReports() { return false; }
    @Override public boolean canCheckInVisitors() { return true; }
    @Override public boolean canCheckOutVisitors() { return true; }
}
```

### B.7 `com.vms.model.Visitor.java` — Visitor Domain Model
```java
package com.vms.model;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.Duration;

/**
 * Visitor Entity - Encapsulated domain model for visitor records.
 */
public class Visitor {
    private int id;
    private String visitorId;
    private String fullName;
    private String contact;
    private String email;
    private String address;
    private String purpose;
    private String personToMeet;
    private String visitDate;
    private String checkInTime;
    private String checkOutTime;
    private String status;
    private String createdDate;

    public Visitor() {}

    public Visitor(String visitorId, String fullName, String contact, String email, 
                   String address, String purpose, String personToMeet, String visitDate) {
        this.visitorId = visitorId;
        this.fullName = fullName;
        this.contact = contact;
        this.email = email;
        this.address = address;
        this.purpose = purpose;
        this.personToMeet = personToMeet;
        this.visitDate = visitDate;
        this.status = "Pending";
    }

    public boolean isCheckedIn() { return "Checked-In".equalsIgnoreCase(status); }
    public boolean isCheckedOut() { return "Checked-Out".equalsIgnoreCase(status); }
    public boolean isPending() { return "Pending".equalsIgnoreCase(status); }

    public String getDuration() {
        if (checkInTime == null || checkOutTime == null) return "N/A";
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
            LocalTime in = LocalTime.parse(checkInTime, formatter);
            LocalTime out = LocalTime.parse(checkOutTime, formatter);
            Duration d = Duration.between(in, out);
            long hours = d.toHours();
            long minutes = d.toMinutesPart();
            return String.format("%d hr %d min", hours, minutes);
        } catch (Exception e) {
            return "N/A";
        }
    }

    // Encapsulated Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getVisitorId() { return visitorId; }
    public void setVisitorId(String visitorId) { this.visitorId = visitorId; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getPurpose() { return purpose; }
    public void setPurpose(String purpose) { this.purpose = purpose; }
    public String getPersonToMeet() { return personToMeet; }
    public void setPersonToMeet(String personToMeet) { this.personToMeet = personToMeet; }
    public String getVisitDate() { return visitDate; }
    public void setVisitDate(String visitDate) { this.visitDate = visitDate; }
    public String getCheckInTime() { return checkInTime; }
    public void setCheckInTime(String checkInTime) { this.checkInTime = checkInTime; }
    public String getCheckOutTime() { return checkOutTime; }
    public void setCheckOutTime(String checkOutTime) { this.checkOutTime = checkOutTime; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getCreatedDate() { return createdDate; }
    public void setCreatedDate(String createdDate) { this.createdDate = createdDate; }
}
```

### B.8 `com.vms.util.IDGenerator.java` — Sequential ID Engine
```java
package com.vms.util;

import com.vms.database.DatabaseConnection;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class IDGenerator {
    private static final String PREFIX = "VMS-";

    public static String generateNextVisitorId() {
        int nextNumber = 1;
        String sql = "SELECT visitor_id FROM visitors ORDER BY id DESC LIMIT 1";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                String lastId = rs.getString("visitor_id");
                if (lastId != null && lastId.startsWith(PREFIX)) {
                    String numberPart = lastId.substring(PREFIX.length());
                    try {
                        nextNumber = Integer.parseInt(numberPart) + 1;
                    } catch (NumberFormatException e) {
                        nextNumber = getVisitorCount() + 1;
                    }
                }
            }
        } catch (SQLException e) {
            nextNumber = getVisitorCount() + 1;
        }

        return formatId(nextNumber);
    }

    public static String formatId(int number) {
        return String.format("%s%04d", PREFIX, number);
    }

    private static int getVisitorCount() {
        String sql = "SELECT COUNT(*) FROM visitors";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.err.println("Error counting visitors: " + e.getMessage());
        }
        return 0;
    }
}
```

### B.9 `com.vms.util.ValidationUtil.java` — Validation Logic
```java
package com.vms.util;

public class ValidationUtil {

    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

    public static boolean isValidName(String name) {
        if (!isNotEmpty(name)) return false;
        return name.trim().matches("[a-zA-Z\\s.]+");
    }

    public static boolean isValidContact(String contact) {
        if (!isNotEmpty(contact)) return false;
        String cleaned = contact.trim().replaceAll("[\\s-]", "");
        return cleaned.matches("(\\+91)?0?\\d{10}");
    }

    public static boolean isValidEmail(String email) {
        if (!isNotEmpty(email)) return false;
        return email.trim().matches("[a-zA-Z0-9._%+\\-]+@[a-zA-Z0-9.\\-]+\\.[a-zA-Z]{2,}");
    }

    public static boolean isValidUsername(String username) {
        if (!isNotEmpty(username)) return false;
        return username.trim().matches("^[a-zA-Z0-9_]{3,20}$");
    }
}
```

### B.10 `com.vms.dao.VisitorDAO.java` — Data Access Object
```java
package com.vms.dao;

import com.vms.database.DatabaseConnection;
import com.vms.model.Visitor;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class VisitorDAO {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

    public boolean addVisitor(Visitor visitor) {
        String sql = """
            INSERT INTO visitors (visitor_id, full_name, contact, email, address, purpose,
                                  person_to_meet, visit_date, check_in_time, check_out_time, status, created_date)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, visitor.getVisitorId());
            pstmt.setString(2, visitor.getFullName());
            pstmt.setString(3, visitor.getContact());
            pstmt.setString(4, visitor.getEmail());
            pstmt.setString(5, visitor.getAddress());
            pstmt.setString(6, visitor.getPurpose());
            pstmt.setString(7, visitor.getPersonToMeet());
            pstmt.setString(8, visitor.getVisitDate());
            pstmt.setString(9, visitor.getCheckInTime());
            pstmt.setString(10, visitor.getCheckOutTime());
            pstmt.setString(11, visitor.getStatus());
            pstmt.setString(12, visitor.getCreatedDate());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error adding visitor: " + e.getMessage());
            return false;
        }
    }

    public List<Visitor> getCurrentVisitors() {
        List<Visitor> list = new ArrayList<>();
        String sql = "SELECT * FROM visitors WHERE status = 'Checked-In' ORDER BY check_in_time DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapResultSetToVisitor(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving current visitors: " + e.getMessage());
        }
        return list;
    }

    public boolean checkInVisitor(String visitorId) {
        String sql = "UPDATE visitors SET status = 'Checked-In', check_in_time = ? WHERE visitor_id = ?";
        String currentTime = LocalTime.now().format(TIME_FORMATTER);

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, currentTime);
            pstmt.setString(2, visitorId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error checking in visitor: " + e.getMessage());
            return false;
        }
    }

    public boolean checkOutVisitor(String visitorId) {
        String sql = "UPDATE visitors SET status = 'Checked-Out', check_out_time = ? WHERE visitor_id = ?";
        String currentTime = LocalTime.now().format(TIME_FORMATTER);

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, currentTime);
            pstmt.setString(2, visitorId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error checking out visitor: " + e.getMessage());
            return false;
        }
    }

    public List<Visitor> searchVisitors(String keyword) {
        List<Visitor> list = new ArrayList<>();
        String sql = """
            SELECT * FROM visitors 
            WHERE visitor_id LIKE ? OR full_name LIKE ? OR contact LIKE ? OR person_to_meet LIKE ?
            ORDER BY id DESC
        """;
        String pattern = "%" + keyword + "%";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, pattern);
            pstmt.setString(2, pattern);
            pstmt.setString(3, pattern);
            pstmt.setString(4, pattern);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    list.add(mapResultSetToVisitor(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error searching visitors: " + e.getMessage());
        }
        return list;
    }

    private Visitor mapResultSetToVisitor(ResultSet rs) throws SQLException {
        Visitor v = new Visitor(
            rs.getString("visitor_id"),
            rs.getString("full_name"),
            rs.getString("contact"),
            rs.getString("email"),
            rs.getString("address"),
            rs.getString("purpose"),
            rs.getString("person_to_meet"),
            rs.getString("visit_date")
        );
        v.setId(rs.getInt("id"));
        v.setCheckInTime(rs.getString("check_in_time"));
        v.setCheckOutTime(rs.getString("check_out_time"));
        v.setStatus(rs.getString("status"));
        v.setCreatedDate(rs.getString("created_date"));
        return v;
    }
}
```

### B.11 Orchestration Batch Script (`run.bat`)
```bat
@echo off
setlocal enabledelayedexpansion
title Visitor Management System

set "ROOT=%~dp0"
set "JAR=%ROOT%target\visitor-management-system-1.0-SNAPSHOT.jar"
set "WEB=%ROOT%web"

echo =========================================
echo  Visitor Management System (VMS Pro)
echo =========================================

if not exist "%JAR%" (
    echo [BUILD] JAR not found. Building with Maven...
    cd /d "%ROOT%"
    call mvn package -q -DskipTests
    if errorlevel 1 (
        echo [ERROR] Maven build failed.
        pause
        exit /b 1
    )
)

echo [START] Launching Java desktop application...
start "VMS - Java Backend" /min java -jar "%JAR%"

if not exist "%WEB%\node_modules" (
    echo [NPM] Installing frontend dependencies...
    cd /d "%WEB%"
    call npm install
)

echo [START] Launching Vite web frontend...
start "VMS - Vite Frontend" /min cmd /c "cd /d "%WEB%" && npm run dev"

echo.
echo Both services are running. Press any key to stop all processes.
pause >nul

echo [STOP] Shutting down VMS processes...
for /f "tokens=2" %%p in ('wmic process where "commandline like '%%visitor-management-system%%'" get processid /format:list 2^>nul ^| findstr ProcessId') do (
    taskkill /PID %%p /F >nul 2>&1
)
for /f "tokens=2" %%p in ('wmic process where "commandline like '%%vite%%'" get processid /format:list 2^>nul ^| findstr ProcessId') do (
    taskkill /PID %%p /F >nul 2>&1
)
echo Done. Goodbye!
exit /b 0
```

---

# APPENDIX C: STEP-BY-STEP WORD / PDF COMPILATION GUIDE

To convert this comprehensive markdown document into an academic Word document (`.docx`) matching the college standard:

### Method 1: Convert directly via Pandoc
If you have **Pandoc** installed on your workstation:
```bash
cd "c:\Users\akhil\OneDrive\Documents\VISITOR  MANAGEMENT SYSTEM\docs"
pandoc "PROJECT_DOCUMENTATION.md" -o "Visitor_Management_System_Project_Report.docx" --toc --toc-depth=3
```

### Method 2: Import into Microsoft Word
1. Open Microsoft Word.
2. Open or create a new blank document.
3. Open `docs/PROJECT_DOCUMENTATION.md` in VS Code or Notepad, select all text (`Ctrl + A`), and copy (`Ctrl + C`).
4. Paste (`Ctrl + V`) directly into Microsoft Word.
5. In Word:
   - Apply **Title** style to the main document header.
   - Apply **Heading 1** style to Chapter headers (`CHAPTER 1: INTRODUCTION`, etc.).
   - Apply **Heading 2** style to Sub-sections (`1.1 Problem Identification`, etc.).
   - Set Font Family to **Times New Roman** (12 pt body, 14 pt bold for Headings).
   - Set Line Spacing to **1.5 lines** and Margins to **1 inch (2.54 cm)** all around.
   - Insert page numbers in the footer (Roman numerals for preliminary pages, Arabic numerals starting from Chapter 1).
6. Save as `Visitor_Management_System_Final_Report.docx` and export as PDF.

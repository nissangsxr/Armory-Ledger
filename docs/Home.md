# Armory Ledger — Formal Project Outline

## I. Project Description

- **A. Application identity.** Armory Ledger is an Android recordkeeping application for organizing personal inventory and related administrative logs in one place.
- **B. Intended users.** The application is designed for responsible adult owners or authorized record custodians who need a private, organized ledger.
- **C. Project scope.** The supplied wireframe defines a dashboard, firearm inventory, ammunition inventory and range-session log, with access to a maintenance log. The reconstructed source implements these as local record categories; the specialized wireframe fields remain design targets.

## II. Problem Addressed

- **A. Existing problem.** Paper records and scattered notes can be difficult to retrieve, update and reconcile. A centralized ledger provides a consistent place to maintain records.
- **B. Proposed solution.** A dashboard links to categorized records, supports basic record updates and provides a visible record count. The application is intended for documentation, not operational guidance or legal compliance certification.
- **C. Expected value.** A consistent interface reduces fragmented documentation and supports convenient review while keeping personal records off public repositories.

## III. Platform

- **A. Target environment.** Android smartphones and tablets; native Java project opened in Android Studio. The reconstructed project targets API 34, compiles with API 35 and supports API 23 or later.
- **B. Distribution.** GitHub or GitHub Classroom hosts the source, README and Wiki. An APK can be generated through Android Studio or the included GitHub Actions build workflow after successful compilation.
- **C. Access and privacy.** The application is designed for local, offline use. No cloud account, remote database, location tracking or Internet permission is included.

## IV. Front-End and Back-End Support

- **A. User interface.** Native Android views include buttons, an ImageView with a ledger icon, a custom Canvas summary and vertical LinearLayout arrangements. Navigation opens record categories from the dashboard.
- **B. Application logic.** MainActivity initializes views, maintains category arrays, handles navigation and validates a required record label. Event handlers receive arguments through button clicks, dialog callbacks, sensor events and Canvas drawing.
- **C. Data layer.** Category records are represented as JSON arrays and saved in private SharedPreferences. This is a local prototype storage mechanism, not an encrypted database or a server backend.
- **D. Nonvisual components.** A short confirmation tone acknowledges record updates. An optional ambient-light sensor reports its availability without storing measurements; unsupported devices remain usable.

## V. Functionality

- **A. Dashboard.** Displays record counts and entry buttons for four categories; the Canvas renders a total-record summary.
- **B. Record management.** Each category allows users to add, view, edit and delete labeled records. Deletion requires confirmation; empty record labels are rejected.
- **C. Logs.** Range-session and maintenance entries use free-text administrative notes. Dedicated date pickers, firearm selectors and numeric fields shown in the concept are not yet implemented.
- **D. Verification.** The source contains these behaviors, but compilation, installation, persistence, sound and sensor behavior must be verified on Android. The original starter files did not contain a completed app; no APK or test results were supplied.

## VI. Design (Wireframes)

- **A. Home / dashboard.** The concept uses inventory tiles, log shortcuts and bottom navigation.
- **B. Inventory views.** Separate lists provide space for item summaries and add controls.
- **C. Range session log.** The concept illustrates a date, item selector, entry field and save button. The prototype uses a simpler form and dashboard-return navigation.

Original wireframe: see `docs/wireframe.png` in the repository.

## VII. Development and Publication

- **A. Development sequence.** Evidence: supplied four-screen wireframe and two Android Studio starter projects. Reconstruction: native source, local record handling and documentation. Next: build, device testing, refinements and publication. Actual term dates and M5 changelogs were not supplied.
- **B. Reflection.** The project illustrates the importance of translating a visual design into consistent event-driven behavior, separating UI from stored data, and validating functionality before claiming completion.
- **C. Repository and README links.** Repository: https://github.com/OWNER/REPOSITORY  
README: https://github.com/OWNER/REPOSITORY/blob/main/README.md  
Wiki: https://github.com/OWNER/REPOSITORY/wiki  
Replace OWNER and REPOSITORY with the assigned GitHub details before submission.

## References

- Supplied wireframe (page 1) and Java/XML starter files, preserved in `original/`.
- [GitHub Skills: Introduction to GitHub](https://github.com/skills/introduction-to-github)
- [GitHub Docs: Hello World](https://docs.github.com/en/get-started/using-github/hello-world)

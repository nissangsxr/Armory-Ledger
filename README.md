# Armory Ledger

**Android application project | Native Java | Offline administrative recordkeeping**

Armory Ledger organizes personal inventory and administrative records into a private, local ledger. The application is a reconstructed prototype based on the submitted four-screen wireframe and two Android Studio starter projects. It is not a tool for operational advice, and is not a legal-compliance certification system.

## 1. Project description and problem
The project addresses fragmented paper and digital records by providing one dashboard and categorized record lists. Intended users are responsible adult owners and authorized record custodians. The UI emphasizes clear navigation, record updates and local storage.

## 2. Platform and technical architecture
- Android native Java, minimum API 23; compile API 35; target API 34.
- Android Gradle Plugin 8.7.3, Gradle 8.9, JDK 17.
- Native Android views and event listeners; no external app libraries or remote service.
- Local JSON arrays persisted through private SharedPreferences. No encryption beyond Android's app sandbox is implemented. Backups are disabled; removing the app may erase records.
- No Internet, location, or camera permission is requested. Do not upload actual personal records to GitHub.

## 3. Functionality and rubric mapping
| Requirement | Reconstructed source | Status |
|---|---|---|
| Button | Dashboard navigation; add, edit, delete, save | Source present; device test pending |
| Image | Vector ledger icon and ImageView | Source present; device test pending |
| Canvas | Custom summary view | Source present; device test pending |
| Sound | ToneGenerator notification acknowledgment | Source present; device test pending |
| Arrangements | LinearLayout and ScrollView | Source present; device test pending |
| Sensor | Optional ambient-light sensor availability | Source present; device test pending |
| Behaviors, arguments, variables | Java callbacks (`View`, dialog, sensor, Canvas) and category arrays | Native Java equivalents; no visual Block Editor project supplied |
| Functionality | Local add/view/edit/delete and basic validation | Build and runtime tests pending |

The prototype uses general label and note fields in four categories, without automatic inventory deductions or operational features. The wireframe's specialized input controls and bottom navigation are not implemented. The rubric mentions a visual Block Editor; this is a native Android Studio project. Confirm with the instructor that Java event handlers satisfy this requirement.

## 4. Design
![Original supplied wireframe](docs/wireframe.png)

The original concept (page 1 of the supplied wireframe document) depicts a dashboard, two inventory lists and a range-session form. The reconstructed source uses a simplified dashboard, category pages and reusable record dialogs. The wireframe is not a screenshot of a running application.

## 5. Run the project
1. Install Android Studio, JDK 17 and Android SDK Platform 35. Ensure Gradle 8.9 is available (or configure Android Studio to use it). A Gradle wrapper is not bundled.
2. Extract the ZIP and open the `ArmoryLedger` project root in Android Studio. Sync Gradle. If asked, select the installed SDK location.
3. Start an emulator or connect an Android device (API 23+). Choose the `app` configuration and Run.
4. From a terminal with Gradle on PATH, run `gradle assembleDebug` to produce `app/build/outputs/apk/debug/app-debug.apk`. Alternatively, run the included Android build workflow on GitHub and retrieve its artifact if the build succeeds.
5. Execute the manual checks in [TEST_PLAN.md](docs/TEST_PLAN.md); capture real screenshots and record outcomes before presenting the app as complete.

**Build status:** Source authored and organized; Android SDK/Gradle were unavailable in the preparation environment. No build, APK or runtime test is claimed. The supplied starter projects lacked necessary layouts, resources and Gradle files; originals are preserved separately and excluded from the new build.

## 6. Development record
See [CHANGELOG.md](CHANGELOG.md). It records supplied evidence and reconstruction rather than inventing original milestone dates. The M5 submission and original changelog were not supplied. Add verified course milestones and dates before submission.

## 7. Publication
- Formal outline and Wiki text: [docs/Home.md](docs/Home.md).
- Reflection and manual verification: [docs/TEST_PLAN.md](docs/TEST_PLAN.md).
- Publish the actual APK and source ZIP to a GitHub release, then generate a QR code pointing to the actual APK download URL. See [docs/PUBLISH.md](docs/PUBLISH.md).
- Replace placeholders in the Word outline with the assigned repository, README and Wiki URLs. Add the correct student name to the presentation.

## References
- Original course submissions in `original/` (wireframe and Java/XML starter files).
- [GitHub Skills — Introduction to GitHub](https://github.com/skills/introduction-to-github)
- [GitHub Docs — Hello World](https://docs.github.com/en/get-started/using-github/hello-world)
- [GitHub Docs — Adding or editing wiki pages](https://docs.github.com/en/communities/documenting-your-project-with-wikis/adding-or-editing-wiki-pages)
- [GitHub Docs — Managing releases](https://docs.github.com/en/repositories/releasing-projects-on-github/managing-releases-in-a-repository)

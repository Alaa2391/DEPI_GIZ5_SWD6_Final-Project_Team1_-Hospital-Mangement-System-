\# HMS Automation Testing Framework



\## 1. Project Overview



This project provides a shared UI automation testing framework for the Hospital Management System (HMS), developed as part of the DEPI Software Testing graduation project.



The framework follows the Page Object Model (POM) design pattern to support maintainability, reusability, and independent module development.



\## 2. Technology Stack



\- Java JDK 17

\- Apache Maven

\- Selenium WebDriver

\- TestNG

\- IntelliJ IDEA

\- Git and GitHub

\- Docker



\## 3. Framework Features



\- Centralized WebDriver management

\- Reusable base test and page classes

\- Configuration management

\- Explicit waits

\- Shared administrator authentication

\- Shared module navigation

\- Screenshot capture on test failure during suite execution

\- TestNG and Maven test reports

\- Chrome support, with Edge and Firefox configurations available but not yet verified



\## 4. Project Structure



```

HMS-Automation/

├── src/test/java/com/hms/

│   ├── base/

│   ├── config/

│   ├── driver/

│   ├── listeners/

│   ├── pages/

│   ├── tests/

│   └── utils/

├── src/test/resources/

│   └── config.properties

├── pom.xml

├── testng.xml

├── .gitignore

└── README.md

```



\## 5. Getting Started



\### Prerequisites



\- Install Java JDK 17.

\- Install Apache Maven.

\- Install IntelliJ IDEA.

\- Install Google Chrome.

\- Ensure Git is installed.

\- Ensure the HMS application is running locally.



Verify Java and Maven:



```powershell

java -version

mvn -version

```



\### Clone the Repository



```powershell

git clone https://github.com/Alaa2391/DEPI\_GIZ5\_SWD6\_Final-Project\_Team1\_-Hospital-Mangement-System-.git

```



Navigate to the automation project:



```powershell

cd "DEPI\_GIZ5\_SWD6\_Final-Project\_Team1\_-Hospital-Mangement-System-\\Sprint 3\\HMS-Automation"

```



Open the HMS-Automation folder as a Maven project in IntelliJ IDEA.



\### Configure the Application



The default configuration is located in:



```

src/test/resources/config.properties

```



```properties

base.url=http://localhost:5173

browser=chrome

explicit.wait=10

```



Ensure the HMS application is accessible at the configured URL.



\### Configure Administrator Credentials



Set the following environment variables using your valid local HMS administrator credentials:



```powershell

$env:HMS\_USERNAME = "your\_admin\_username"

$env:HMS\_PASSWORD = "your\_admin\_password"

```



These commands configure credentials for the current PowerShell session only.



For execution through IntelliJ IDEA, configure the same environment variables in the relevant Run Configuration or Windows user environment variables.



Never commit passwords or credentials to GitHub.



\## 6. Running Tests



Run the complete configured test suite:



```powershell

mvn clean test

```



Run a specific test class:



```powershell

mvn "-Dtest=SmokeTest" test

```



Individual test execution may bypass the listener configured in testng.xml.



\## 7. Test Reports and Screenshots



Reports are generated under:



```

target/surefire-reports/

```



Open the HTML report:



```powershell

start .\\target\\surefire-reports\\index.html

```



Failure screenshots are stored under:



```

target/screenshots/

```



Running Maven clean removes previous reports and screenshots.



\## 8. Team Responsibilities



| Team Member | Assigned Module | Branch |

|---|---|---|

| Alaa | Doctors | feature/doctors-automation |

| Esraa | Patients | feature/patients-automation |

| Toqa | Admissions | feature/admissions-automation |

| Shaza | Billing | feature/billing-automation |

| Madeha | Appointments | feature/appointments-automation |



All assigned modules are tested using the Administrator role.



\## 9. Development Guidelines



\- Extend AdminBaseTest for administrator module tests.

\- Extend BasePage when creating new Page Object classes.

\- Use DashboardPage for module navigation.

\- Keep locators and UI actions inside Page Object classes.

\- Keep assertions and test scenarios inside test classes.

\- Use explicit waits instead of Thread.sleep().

\- Use unique test data to avoid conflicts.

\- Do not depend on the execution order of test cases.

\- Do not modify shared framework classes without team coordination.

\- Register new test classes in testng.xml for suite execution, coordinating changes with the team lead.

\- Do not commit generated reports, screenshots, IDE files, or credentials.



\## 10. Git Workflow



After the shared framework is merged into main:



```powershell

git switch main

git pull origin main

git switch -c feature/your-module-automation

```



Develop and verify your assigned module on your own branch.



Commit and push your changes to your feature branch, then create a Pull Request for review.



Do not push directly to main.



\## 11. Framework Baseline



The shared framework baseline has been verified successfully:



\- Total tests: 9

\- Passed: 9

\- Failed: 0

\- Skipped: 0

\- Build status: SUCCESS



Module-specific automation tests will be developed by the assigned team members.


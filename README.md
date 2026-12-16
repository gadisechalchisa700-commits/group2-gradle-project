\# Group 2 – Gradle Build Automation Project



\## 1. Project Overview



This project demonstrates the use of Gradle as an automation build tool in Java application development.



It was developed as part of the Group 2 Software Engineering Tools and Practices assignment.



\## 2. Objectives



\- Understand Gradle build automation.

\- Create and configure a Java application.

\- Compile Java source code.

\- Manage project dependencies.

\- Perform automated unit testing using JUnit Jupiter.

\- Detect and correct test failures.

\- Generate a Java Archive (JAR) file.

\- Create and execute custom Gradle tasks.



\## 3. Technologies Used



| Technology | Version |

|---|---|

| Java JDK | 17 |

| Gradle | 9.9.4 |

| JUnit Jupiter | Version configured by Gradle |

| Programming Language | Java |

| Build Script | Groovy |

| Operating System | Windows 11 |



\## 4. Project Structure



```text

Group2GradleProject/

│

├── app/

│   ├── src/

│   │   ├── main/java/org/example/

│   │   │   └── App.java

│   │   └── test/java/org/example/

│   │       └── AppTest.java

│   │

│   ├── build.gradle

│   └── build/

│

├── gradle/

├── docs/

│   └── screenshots/

├── gradlew

├── gradlew.bat

├── settings.gradle

├── gradle.properties

├── .gitignore

└── README.md

```



\## 5. Implementation



The application displays a welcome message:



"Welcome to Group 2 Software Engineering!"



The project contains two JUnit tests:



\- studentMessageIsCorrect(): verifies the expected welcome message.

\- studentMessageIsNotNull(): verifies that the returned message is not null.



\## 6. Gradle Commands



| Command | Description |

|---|---|

| gradle build | Builds the application and runs tests. |

| gradle test | Runs automated tests. |

| gradle run | Executes the Java application. |

| gradle clean | Removes generated build files. |

| gradle tasks | Lists available Gradle tasks. |

| gradle welcomeGroup2 | Executes the custom task. |

| gradle clean build | Cleans and rebuilds the project. |



\## 7. Custom Gradle Task



The project includes a custom task named `welcomeGroup2`.



It displays:



\- Welcome to Group 2 Software Engineering!

\- We are learning Gradle Build Automation.



\## 8. Testing



JUnit Jupiter is used for automated unit testing.



The project demonstrates:

\- Successful automated tests.

\- An intentional failed test.

\- Correction of the failed test.

\- Successful test execution after correction.



\## 9. Build Output



Gradle successfully builds the project and generates a JAR package in:



`app/build/libs/`



\## 10. Conclusion



This project demonstrates how Gradle automates Java application building, testing, and packaging. It also provides practical experience with JUnit Jupiter and custom Gradle tasks.


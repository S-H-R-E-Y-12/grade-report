# Grade Report

Give the app whole-number scores from 0 to 100. It prints the count,
average, lowest score, highest score and letter grade. Run without arguments
to try four sample scores.

## Build and run

Open the folder containing `pom.xml` in VS Code. Use a JDK version 17 or
newer. The Maven Wrapper downloads Maven 3.9.11 on the first build, so
you'll need an internet connection for the initial setup.

In a Windows PowerShell terminal, run

```powershell
.\mvnw.cmd clean verify
java -jar target/grade-report-1.0.0.jar 82 95 78 89
```

On Linux or macOS use `./mvnw clean verify` for the first command.

```text
Scores: 4
Average: 86.00
Lowest: 78
Highest: 95
Grade: B
```

Grades use the unrounded average. A starts at 90, B at 80, C at 70 and
D at 60. Anything lower earns F. Invalid input returns exit code 1.

## Reproduce the Jenkins Freestyle build

Use a Windows node with Git and a JDK on PATH, and the Jenkins Git and
JUnit plugins installed.

1. Create a Freestyle project named `grade-report`.
2. Under Source Code Management, choose Git. Use
   `https://github.com/S-H-R-E-Y-12/grade-report.git` and branch `*/main`.
3. Add an **Execute Windows batch command** build step.

   ```bat
   call mvnw.cmd -B -ntp clean verify
   if errorlevel 1 exit /b 1
   java -jar target\grade-report-1.0.0.jar 82 95 78 89
   if errorlevel 1 exit /b 1
   ```

4. Publish JUnit test results from `target/surefire-reports/TEST-*.xml`
   and archive `target/*.jar` after successful builds.
5. Save and select **Build Now**. Open the build to view the console,
   test results and downloadable JAR.

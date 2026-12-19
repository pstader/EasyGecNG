# EasyGecNG - Development Guidelines

## Tools

- A Java IDE such as IntelliJ or Eclipse
- Gradle, through the included wrapper (`./gradlew` on Linux/macOS, `gradlew.bat` on Windows). No separate install needed.
- Git for source control; repo is on github
- Javadoc for documentation generation (aspirational; not used yet)

## Project

### Language/SDK

- Use simple Java to make it easier to read (POJO or close)
- Swing UI

EasyGecNG targets Java 21. The old Java 8 dependency came from an unused JavaFX import (JavaFX left the JDK after
Java 8) and from the Applet sound API, which is deprecated for removal. Both have been replaced.

Java 18 and later read and write files as UTF-8 by default, where Java 8 used the operating system's encoding.
To keep CSV and HTML files compatible with what EasyGec produced before (for example CSV files saved from Excel
on Windows), the app is started with `-Dfile.encoding=COMPAT`. `./gradlew run` does this for you; if you start the
jar by hand, add that option.

### Building and running

- `./gradlew build` compiles everything, runs the tests and makes `build/libs/easygecng-all.jar`, a runnable jar
  with all dependencies included.
- `./gradlew run` starts the app.
- `java -Dfile.encoding=COMPAT -jar build/libs/easygecng-all.jar` runs the built jar.
- In IntelliJ, open the folder as a Gradle project (File > Open, pick `build.gradle`).

Source files are UTF-8.

### Libraries

Minimize use to keep it simple.

- GecoSI for SPORTident communication. Its source is included in the `gecosi/` folder (MIT license, from
  https://github.com/sdenier/GecoSI) so it can be built and adapted together with EasyGecNG. It still uses RXTX for
  serial port access; moving it to jSerialComm is the next step.
- jSerialComm (from Maven Central) for listing serial ports
- JDOM 1 (`lib/jdom.jar`) for XML

### Good Practices

- We should be using test-drive development, but we haven't figured out how to do that yet.
- Documentation should be provided using javadoc comments on classes and methods.

## Workflows

### Development

- fork the project
- make your changes
- make a pull request
- go through the review process
- your changes will be merged into the main repository after a successful review

### Continuous release

- main branch is always releasable.
- stable releases (the archive bundle with runnable jar, doc, other files...) are built and tagged from time to time from main.
- development happens in parallel branches, which are merged into main when finished. 
- in the future, we'd like any push to the repository to trigger an automated build, which compile the code and runs tests. 
  This would be implemented with something like GitHub Actions or Travis.

### Create a release bundle

We need to figure out how to do this. The NG developers switched to Intellij from Eclipse on the recommendation of 
an advisor. We were thinking to use Gradle but there are examples of GecoSI-dependent software that use Ant that 
we might emulate. The bundle would ideally include:

- help or doc folder with user documentation
- a jar for development version
- a jar for stable release
- a distribution bundle including jar, user doc, and other files

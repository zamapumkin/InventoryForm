# InventoryForm

Small Java/Maven project for inventory form automation (tests under src/test/java).

## Prerequisites

- Java JDK 11 or newer installed and JAVA_HOME set
- Apache Maven 3.6+ installed and on your PATH
- Recommended: an IDE (IntelliJ IDEA, Eclipse) that supports Maven projects

## Quick commands (PowerShell)

Check Maven and Java versions:

```powershell
mvn -v
java -version
```

Run all tests:

```powershell
mvn test
```

Run a single test class (example):

```powershell
mvn -Dtest=Basics.Inventory test
```

Run a single test method (example):

```powershell
mvn -Dtest=Basics.Inventory#testMethodName test
```

## Project structure

- `pom.xml` - Maven project descriptor
- `src/main/java` - application code (currently empty)
- `src/test/java` - test sources (see `Basics/Test.java`)

## Notes

- `Basics/Test.java` currently contains a minimal test class placeholder.
- If you add dependencies, update `pom.xml` and run `mvn -U test` to refresh.

## Next steps / Tips

- Add real test methods under `src/test/java/Basics`.
- Use your IDE to import the Maven project for easier editing and running.

If you'd like, I can also add a sample test method or a simple README badge and CI instructions.

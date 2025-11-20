# java-template-project
A simple template for new Java projects
## Maven

To run tests:

```bash
mvn clean test
```

To create a single jar with all dependencies:

```bash
mvn package
```

The jar will be created in the `target` folder: `target/prova-0.0.0-jar-with-dependencies.jar`

To run the jar:
```bash
java -jar target/prova-0.0.0-jar-with-dependencies.jar
````
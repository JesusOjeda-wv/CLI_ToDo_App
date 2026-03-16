# CLI Todo
A simple command-line to-do list application built with Java, Picocli, and AWS DynamoDB

## Prerequisites
- Java
- Maven
- AWS account with DynamoDB access
- AWS credentials configured
- AWS region set

## Build
```bash
mvn clean package
```

## Usage
```bash
# show help
java -jar target/CLI_ToDo_App-1.0-SNAPSHOT.jar --help

#Add a task
java -jar target/CLI_ToDo_App-1.0-SNAPSHOT.jar add "add a task"

#List all task

java -jar target/CLI_ToDo_App-1.0-SNAPSHOT.jar list

#Mark task as complete
java -jar target/CLI_ToDo_App-1.0-SNAPSHOT.jar complete <id> 

#Delete a task
java -jar target/CLI_ToDo_App-1.0-SNAPSHOT.jar delete <id>
```

## Tech Stack
 
- **Java**
- **Picocli** - CLI framework for subcommand routing and argument parsing
- **AWS SDK v2** (DynamoDB Enhanced Client) - ORM-Style DynamoDB access using annotated Java Beans
- **Maven** - build tool with shade plugin for fat JAR packaging

## DynamoDB Table
The app automatically creates a Todo table on the first run if it doesn't already exist

| Attribute   | Type   | Role          |
|-------------|--------|---------------|
| `id`        | String | Partition Key |
| `title`     | String |               |
| `status`    | String |               |
| `createdAt` | String |               |
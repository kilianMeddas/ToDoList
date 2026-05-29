# JavaFX ToDo List

A simple GUI ToDo List application built with JavaFX and JSON storage.

---

# Table of Contents

* [About the Project](#about-the-project)
* [Features](#features)
* [Technologies Used](#technologies-used)
* [Project Structure](#project-structure)
* [How It Works](#how-it-works)
* [Main Components](#main-components)
* [Installation](#installation)
* [Future Improvements](#future-improvements)
* [Purpose of the Project](#purpose-of-the-project)
* [Author](#author)

---

## About the Project

This project is a desktop ToDo List application created to practice and improve Java skills, especially with:

* JavaFX GUI development
* Event handling
* JSON file manipulation
* Object-oriented programming

The application allows users to manage tasks through a simple graphical interface.

The main features of the application are:

* Add tasks
* Edit tasks
* Delete tasks

This project was mainly built for learning purposes while creating something useful.

---

## Features

* Add tasks
* Edit existing tasks
* Delete tasks
* Save tasks locally using JSON
* Double-click task to delete quickly
* Persistent storage between sessions
* Simple and clean JavaFX interface

---

## Technologies Used

* Java
* JavaFX
* Maven
* JSON.simple

---

## Project Structure

```text id="q52o4s"
ToDoList/
│
├── .gitignore
├── pom.xml
├── dependency-reduced-pom.xml
├── ToDoList.json
│
├── .github/
│   └── modernize/
│       └── java-upgrade/
│           └── hooks/
│               └── scripts/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── Task.java
│   │   │   └── ToDoList.java
│   │   │
│   │   └── resources/
│   │
│   └── test/
│       └── java/
│
└── target/
    ├── classes/
    ├── generated-sources/
    ├── generated-test-sources/
    ├── maven-archiver/
    ├── maven-status/
    ├── test-classes/
    ├── original-ToDoList-1.0-SNAPSHOT.jar
    └── ToDoList-1.0-SNAPSHOT.jar
```

### Important Files

| File            | Description                          |
| --------------- | ------------------------------------ |
| `ToDoList.java` | Main JavaFX application              |
| `Task.java`     | Task model class                     |
| `ToDoList.json` | Stores tasks locally in JSON format  |
| `pom.xml`       | Maven configuration and dependencies |
| `target/`       | Generated build files                |
| `.gitignore`    | Files ignored by Git                 |

---

## How It Works

Tasks are stored inside a local JSON file called:

```text id="0ehxjf"
ToDoList.json
```

Each task contains:

```json id="5n7nh7"
{
  "id": 0,
  "Task": "Example task"
}
```

The application automatically:

* Loads tasks at startup
* Saves new tasks
* Updates edited tasks
* Removes deleted tasks

---

## Main Components

### Add Task

Users can type a task into the input field and press **Add** or press the **enter** key.

### Edit Task

Select a task and press **Edit** or press the **enter** key to modify it.

### Delete Task

Select a task and press **Delete**.

You can also double-click a task to delete it quickly.

---

## Installation

### Requirements

* Java 17 or higher
* JavaFX SDK
* Maven

---

### Clone the Repository

```bash id="30s0v8"
git clone https://github.com/kilianMeddas/ToDoList.git
```

---

### Run the Project

Using Maven:

```bash id="qv9uc5"
mvn clean javafx:run
```

---

## Future Improvements

Possible future features:

* Better UI styling
* Drag-and-drop task organization

---

## Purpose of the Project

This project was mainly created for learning purposes.

The goal was to build something useful while practicing:

* Java programming
* GUI application development
* File persistence with JSON
* Maven project management

---

## Author

Made by Kilian Meddas

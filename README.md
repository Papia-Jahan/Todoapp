# My To-Do List (Java Swing)

A simple desktop To-Do List application built with **Java Swing** and
**Object-Oriented Programming (OOP)** concepts. It allows users to
create, view, complete, undo, and delete Study, Work, and Personal
tasks.

## Features

-   Add tasks with a title and task-specific information.
-   Choose from three task types:
    -   **Study** --- stores a subject.
    -   **Work** --- stores a deadline.
    -   **Personal** --- stores a note.
-   Mark a selected task as done or undo its completed status.
-   Delete a selected task.
-   Display tasks in a Swing list.
-   Use different text colors for task types; completed tasks appear
    gray.
-   Press **Enter** in the title field to add a task.
-   Validate that a task title is not empty.

## Technologies

-   Java
-   Java Swing (`javax.swing`)
-   Java AWT (`java.awt`)

## Project Structure

``` text
YourProjectFolder/
├── Task.java
├── StudyTask.java
├── WorkTask.java
├── PersonalTask.java
├── TodoApp.java
└── README.md
```

## Requirements

-   JDK installed (JDK 8 or later recommended).
-   A terminal/command prompt, or a Java IDE such as IntelliJ IDEA,
    Eclipse, or VS Code with Java support.

Check that Java is installed:

``` bash
java -version
javac -version
```

## How to Run

1.  Put all five `.java` files in the same folder.

2.  Open a terminal or command prompt in that folder.

3.  Compile the source files:

    ``` bash
    javac *.java
    ```

4.  Run the application:

    ``` bash
    java TodoApp
    ```

The **My To-Do List** window should open.

## How to Use

1.  Select a task type: `Study`, `Work`, or `Personal`.
2.  Enter a task title.
3.  Enter the related information:
    -   Study: subject name.
    -   Work: deadline.
    -   Personal: note.
4.  Click **Add**, or press Enter while the title field is active.
5.  Select a task and click **Mark Done / Undo** to change its status.
6.  Select a task and click **Delete** to remove it.

If no extra information is entered, the application uses `-` as the
detail value. A task title is required.

## OOP Concepts Used

-   **Inheritance:** `StudyTask`, `WorkTask`, and `PersonalTask` extend
    the abstract `Task` class.
-   **Abstraction:** `Task` defines the common task properties and
    abstract methods `getType()` and `getDetails()`.
-   **Polymorphism:** The application stores different child objects
    using the parent type `Task`. Each child class provides its own
    implementation of the abstract methods.
-   **Encapsulation:** Task fields are private and accessed or updated
    through methods.

## Notes and Limitations

-   Tasks are stored in memory while the application is running.
-   Tasks are not saved to a file or database, so the list is cleared
    when the application closes.
-   The application requires a graphical desktop environment to display
    its Swing interface.

## Author

Add your name here.

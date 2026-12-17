# Main Menu App

A Java Swing application with a menu that lets the user:

- Show the current date and time in the text area
- Save the text area contents to `log.txt`, with a timestamp for each entry
- Change the background to a randomly generated shade of green, shown with its hex code
- Exit the program

## Files

- `MainMenuApp.java` builds the window and menu
- `ColorSelector.java` generates a random green and converts it to hex
- `CurrentDateTime.java` formats the current date and time
- `UserInputWriter.java` appends text to `log.txt`

## How to run

From the project folder:

    javac *.java
    java MainMenuApp
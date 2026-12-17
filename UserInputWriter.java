import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/** Writes user-entered text to a local log file. */
public class UserInputWriter {

  /** Appends text to log.txt and returns a success or error message. */
  public String saveToFile(String userInput) {
    // UPDATED: don't save an empty entry if the text area is blank
    if (userInput.trim().isEmpty()) {
      return "Nothing to save. Please type something first.";
    }
    // All entries are stored in this file in the program's working directory.
    String filePath = "log.txt";

    // Append mode preserves existing log entries instead of replacing the file.
    try (PrintWriter writer =
             new PrintWriter(new FileWriter(filePath, true))) {
      // UPDATED: add a timestamp so each log entry shows when it was saved,
      // reusing the CurrentDateTime class instead of writing new date code
      CurrentDateTime dateTime = new CurrentDateTime();
      writer.println("[" + dateTime.dateTimeOutput() + "] " + userInput);
    } catch (IOException e) {
      // Include the I/O error details so the caller knows why writing failed.
      return "Unable to write input: " + e.getMessage();
    }

    // Returning text lets the Swing interface show a success notification.
    return "Input written to file log.txt";
  }
}
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** Formats the current local date and time. */
public class CurrentDateTime {
  // This pattern includes month name, date, 12-hour time, and AM/PM.
  private static final DateTimeFormatter DATE_FORMATTER =
      DateTimeFormatter.ofPattern("MMMM dd, yyyy hh:mm:ss a");

  /** Returns the current date and time as a formatted String. */
  public String dateTimeOutput() {
    // Read the computer's current local date and time.
    LocalDateTime date = LocalDateTime.now();

    // Convert that value into the configured readable text format.
    String text = date.format(DATE_FORMATTER);
    return text;
  }
}
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CurrentDateTime {
  private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("MMMM dd, yyyy hh:mm:ss a");

  public String dateTimeOutput(){
    LocalDateTime date = LocalDateTime.now();
    String text = date.format(DATE_FORMATTER);
    return text;
  }
} 
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CurrentDateTime{

  public String dateTimeOutput(){
    LocalDateTime date = LocalDateTime.now();
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM dd, yyyy hh:mm:ss a");
    String text = date.format(formatter);
    return text;
  }
} 
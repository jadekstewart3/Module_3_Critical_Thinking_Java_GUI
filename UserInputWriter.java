import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class UserInputWriter {

  public String saveToFile(String userInput){
    String filePath = "log.txt";
    try(PrintWriter writer = new PrintWriter(new FileWriter(filePath, true))){
      writer.println(userInput);
    } catch (IOException e){
      return "Unable to write input: " + e.getMessage();
    }
    return "Input written to file log.txt";
  }
}
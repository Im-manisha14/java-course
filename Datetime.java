
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class Datetime {
  public static void main(String[] args){
    LocalDateTime datetime=LocalDateTime.now();
    DateTimeFormatter format=DateTimeFormatter.ofPattern("DD-MM-YYYY HH:mm:ss");
    String newDateTime=datetime.format(format);
    System.out.println(newDateTime);
   
  }
}

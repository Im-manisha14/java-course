import java.util.Scanner;

public enum Day {
  SUNDAY(1),
  MONDAY(2),
  TUESDAY(3), 
  WEDNESDAY(4),
  THURSDAY(5),
  FRIDAY(6),
  SATURDAY(7);
  
  private final int DayNumber;

  Day(int DayNumber){
    this.DayNumber=DayNumber;
    
  }
  public int getDayNumber(){
    return this.DayNumber;
  }
}
class EnumExample{
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter a day: ");
    String response=sc.nextLine().toUpperCase();
   
    try{
      Day day=Day.valueOf(response);
      switch(day){
        case MONDAY,
            TUESDAY,
            WEDNESDAY,
            THURSDAY,
            FRIDAY -> System.out.println(day + " is a Weekday.");
          
        case SATURDAY,
            SUNDAY ->  System.out.println(day + " is a Weekend.");
           

      }
    
    }
    catch(IllegalArgumentException e){
      System.out.println("Invalid day entered.");
    }  
    sc.close();

  }
}

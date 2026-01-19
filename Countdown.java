import java.util.Timer;
import java.util.TimerTask;
import java.util.Scanner;

class Countdown {
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter countdown to start: ");
    int response=sc.nextInt();
    Timer timer=new Timer();
    TimerTask task=new TimerTask(){
      int count=response;
      public void run(){
      
        System.out.println(count);
        count--;

        if(count<=0){
          System.out.println("Happy New Year2026!");
          timer.cancel();
        }
      }

    };
    timer.schedule(task, 1000, 1000);
  }
  
}

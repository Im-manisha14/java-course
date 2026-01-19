import java.util.Timer;
import java.util.TimerTask;

class TimertaskExample {
    public static void main(String[] args) {
        Timer timer=new Timer();
        TimerTask task=new TimerTask(){
          int count=5;
          public void run(){
            System.out.println("Manisha!");
            count--;
            if(count<=0){
              System.out.println("Task completed");
              timer.cancel();
            }
          }
        };
        timer.schedule(task, 1000,3000);
    }
  
}

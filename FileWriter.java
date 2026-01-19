import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.FileNotFoundException;

class FileWriterExample {
  public static void main(String[] args){
    String textPath="C:\\Users\\DELL\\OneDrive\\Documents\\Desktop\\demo.txt";
    String textContent="""
I love my Father
I want be independent
I want to make my Parents Proud
I want to achieve great things in life

        """;
    try(FileWriter writer=new FileWriter(textPath)){
      writer.write(textContent);
      System.out.println("File has been writen");
    }
    catch(FileNotFoundException e){
      System.out.println("File not found");
    }
    catch(IOException e){
      System.out.println("File not found");
    }

  }

  
}

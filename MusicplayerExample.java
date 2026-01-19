import java.io.File;
import java.util.Scanner;
import javax.sound.sampled.*;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.IOException;

public class MusicplayerExample {
    public static void main(String[] args) {

        String filePath = "C:\\Users\\DELL\\OneDrive\\Documents\\Desktop\\java\\src\\main\\resources\\audio\\relaxing-guitar-loop-v8-252351.wav";
        File file = new File(filePath);

        Scanner sc = new Scanner(System.in);

        try {
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);

            String response = "";

            while (!response.equals("Q")) {
                System.out.println("P = Play");
                System.out.println("S = Stop");
                System.out.println("R = Reset");
                System.out.println("Q = Quit");
                System.out.print("Enter your choice: ");

                response = sc.nextLine().toUpperCase();

                switch (response) {
                    case "P":
                        clip.start();
                        break;

                    case "S":
                        clip.stop();
                        break;

                    case "R":
                        clip.setMicrosecondPosition(0);
                        break;

                    case "Q":
                        clip.close();
                        break;

                    default:
                        System.out.println("Not a valid response");
                }
            }

        } catch (UnsupportedAudioFileException e) {
            System.out.println("The specified audio file is not supported.");
        } catch (LineUnavailableException e) {
            System.out.println("Audio line for playing back is unavailable.");
        } catch (IOException e) {
            System.out.println("Error with playing sound.");
        } finally {
            sc.close();
            System.out.println("Bye!");
        }
    }
}

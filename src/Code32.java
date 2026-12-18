import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Code32 {
    public static void main(){

        //Play Audio with Java (.wav , .au , .aiff)

        String filepath = "src\\3 - Why This Kolaveri Di Song.wav";
        File file = new File(filepath);

        try( Scanner scanner = new Scanner(System.in);
             AudioInputStream audioStream = AudioSystem.getAudioInputStream(file)){


            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);


            String response = "";

            while(!response.equals("Q")){

                System.out.println("P = PLAY");
                System.out.println("S = STOP");
                System.out.println("R = RESET");
                System.out.println("Q = QUIT");
                System.out.println("Enter your choice: ");

                response = scanner.next().toUpperCase();

                switch(response){
                    case "P" -> clip.start();
                    case "S" -> clip.stop();
                    case "R" -> clip.setMicrosecondPosition(0);
                    case "Q" -> clip.close();
                    default -> System.out.println("INVALID CHOICE");
                }
            }

        }
        catch(FileNotFoundException e){
            System.out.println("Could not locate file");
        }
        catch(LineUnavailableException e){
            System.out.println("Unable to access audio resource");
        }
        catch(UnsupportedAudioFileException e){
            System.out.println("Audio file is not supported");
        }
        catch(IOException e){
            System.out.println("Something went wrong");
        }
        finally{
            System.out.println("End");
        }
    }
}
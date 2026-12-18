import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public class Code30 {
    public static void main(){

        //Write a File using Java (4 Popular options)

        //FileWriter = Good for small or medium text files
        //BufferedWriter = Better for large amounts of texts
        //PrintWriter = Best for stuctured data, like reports or logs
        //FileOutputStream = Best for primaryfiles (eg..,images, audio files)

        String filepath = "C:\\Users\\deeks\\Desktop\\test.txt";
        String textcontenet = """
                I like pizza
                My sister like burger
                We eat both
                """;

        try(FileWriter writer = new FileWriter(filepath)){
            //writer.write("I like pizza");        We can write either way
            writer.write(textcontenet);
            System.out.println("File has been written");
        }
        catch(FileNotFoundException e){
            System.out.println(" Could not locate the file");
        }
        catch(IOException e){
            System.out.println("Could not write a file");
        }
    }
}
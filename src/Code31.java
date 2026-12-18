import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Code31 {
    public static void main(){

        //Read a file using Java (3 popular options)

        //BufferedReader + FileReader: Best for reading text files line-by-line
        //FileInputStream: Best for binary file (eg.., images,audio files)
        //RandomAccessFile: Best for read/write specific portions of a large file

        String filepath = "C:\\Users\\deeks\\Desktop\\test2.txt";

        try(BufferedReader reader = new BufferedReader(new FileReader(filepath))){
            System.out.println("File exist");
            String line;
            while((line = reader.readLine()) != null){
                System.out.println(line);
            }
        }
        catch(FileNotFoundException e){
            System.out.println("Could not locate file");
        }
        catch(IOException e){
            System.out.println("Something went wrong");
        }
    }
}
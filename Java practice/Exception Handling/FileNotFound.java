import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class FileNotFound {
    public static void main(String[] args) {
      File file = new File("example.txt");
      Scanner sc=null;
      try {
        sc=new Scanner(file);
        while (sc.hasNextLine()) {
            System.out.println(sc.nextLine());
        }
      }catch(FileNotFoundException e){
        System.out.println("File Not Found Exception Occurred");
      }catch(IOException e){
        System.out.println("IO Exception Occurred");
      }
      finally{
        if(sc!=null){
            sc.close();
            System.out.println("Scanner Closed");

        }
      }
    }
}


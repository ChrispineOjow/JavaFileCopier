import java.util.Scanner;
import java.nio.file.Paths;
import java.nio.file.Path;

public class Main{

    static void main(String [] args){

        Scanner input = new Scanner(System.in);
        System.out.print("Enter the path to the file: ");
        String sourceString = input.nextLine(); // The string variable for the source
        Path sourcePath = Paths.get(sourceString); // This is now the variable sourcePath saved using the Path data type
        System.out.print("Enter the path to be copied to: ");
        String destinationString= input.nextLine();
        Path destinationPath = Paths.get(destinationString);

        copyFiles.copyFile(sourcePath, destinationPath);

    }
}
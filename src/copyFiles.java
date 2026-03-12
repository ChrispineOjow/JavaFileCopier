import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;



public class copyFiles {

    static void copyFile(Path source, Path destination){

        try {
            Files.copy(source, destination, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("The File was copied successfully");
        }catch(Exception e){
            System.out.println("There was an error copying the file");
        }
    }
}

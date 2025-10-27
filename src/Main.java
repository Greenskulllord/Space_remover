import java.io.IOException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws IOException {
        new Utils();

        //find the text file first
        String line = Utils.fileFinder();
        //replace the spaces with empty blanks
        line = line.replace(" ", "");
        //print it out
        Utils.Print(line);

    }
}
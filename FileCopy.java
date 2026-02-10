import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileCopy {

    public static void main(String[] args) throws IOException {
        // Create and write to source file (#1)
        FileWriter writer = new FileWriter("source.txt");
        writer.write("Hello, Operating Systems!");
        writer.close();

        System.out.println("File created: source.txt");

        // Copy from source to destination (#2)
        FileReader reader = new FileReader("source.txt");
        FileWriter copyWriter = new FileWriter("destination.txt");

        int ch;

        while ((ch = reader.read()) != -1) {
            copyWriter.write(ch);
        }

        reader.close();
        copyWriter.close();

        System.out.println("File copied successfully.");

        // Read and print (#3)
        FileReader sourceReader = new FileReader("source.txt");
        System.out.print("Reading source.txt: ");

        while ((ch = sourceReader.read()) != -1) {
            System.out.print((char) ch);
        }
        sourceReader.close();

        System.out.println();

        // Read and print (#3)
        FileReader destReader = new FileReader("destination.txt");
        System.out.print("Reading destination.txt: ");

        while ((ch = destReader.read()) != -1) {
            System.out.print((char) ch);
        }
        destReader.close();

    }
}

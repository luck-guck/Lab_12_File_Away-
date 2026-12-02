import javax.swing.JFileChooser;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class FileInspector {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();
        File projectDir = new File(System.getProperty("user.dir") + "/src");
        chooser.setCurrentDirectory(projectDir);
        int result = chooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = chooser.getSelectedFile();
            int lineCount = 0;
            int wordCount = 0;
            int charCount = 0;

            try (BufferedReader reader = new BufferedReader(new FileReader(selectedFile))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                    lineCount++;
                    charCount += line.length();
                    String[] words = line.split("\s+");
                    wordCount += words.length;
                }
            } catch (IOException e) {
                System.out.println("Error reading file: " + e.getMessage());
            }

            System.out.println("\n:):):):):):):):):):):):):):):):):):):):)");
            System.out.println("         FILE SUMMARY REPORT          ");
            System.out.println(":):):):):):):):):):):):):):):):):):):):)");
            System.out.println("File Name:    " + selectedFile.getName());
            System.out.println("Lines:        " + lineCount);
            System.out.println("Words:        " + wordCount);
            System.out.println("Characters:   " + charCount);
            System.out.println(":):):):):):):):):):):):):):):):):):):):)");
        } else {
            System.out.println("No file selected.");
        }
    }
}

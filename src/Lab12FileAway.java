//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the
import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

public class Lab12FileAway {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();
        File workingDirectory = new File(System.getProperty("user.dir") + "/src");
        chooser.setCurrentDirectory(workingDirectory);

        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;
        String fileName = "";

        if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
            File selectedFile = chooser.getSelectedFile();
            Path file = selectedFile.toPath();
            fileName = selectedFile.getName();

            try (InputStream in = Files.newInputStream(file);
                 BufferedReader reader = new BufferedReader(new InputStreamReader(in))) {

                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                    lineCount++;
                    charCount += line.length();

                    if (!line.trim().isEmpty()) {
                        String[] words = line.trim().split("\\s+");
                        wordCount += words.length;
                    }
                }

                System.out.println("\n--- Summary Report ---");
                System.out.println("Name: " + fileName);
                System.out.println("# of lines: " + lineCount);
                System.out.println("# of words: " + wordCount);
                System.out.println("# of characters: " + charCount);

            } catch (IOException e) {
                System.out.println(" file reading error.");
                e.printStackTrace();
            }
        } else {
            System.out.println("please choose a file.");
        }
    }
}

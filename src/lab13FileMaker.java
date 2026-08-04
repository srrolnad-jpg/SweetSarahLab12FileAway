import java.nio.file.Files;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.*;
import javax.swing.JFileChooser;

public class lab13FileMaker {

    // Tracks the current file name so loaded files overwrite the same path
    private static File currentFile = null;

    public static void main(String[] args) {
        Scanner pipe = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();
        boolean done = false;
        boolean needsToBeSaved = false;
        String command = "";

        // FIXED: The do loop opens here
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("A - Add item to list");
            System.out.println("D - Delete item from list");
            System.out.println("I - Insert item on list");
            System.out.println("M - Move item");
            System.out.println("V - View list");
            System.out.println("C - Clear list");
            System.out.println("O - Open file");
            System.out.println("S - Save file");
            System.out.println("Q - Quit");

            command = SafeInput.getRegEXString(pipe, "Enter command", "[AaDdIiMmVvCcOoSsQq]");

            switch (command.toUpperCase()) {
                case "A":
                    add(pipe, list);
                    needsToBeSaved = true;
                    break;
                case "D":
                    delete(pipe, list);
                    needsToBeSaved = true;
                    break;
                case "I":
                    insert(pipe, list);
                    needsToBeSaved = true;
                    break;
                case "M":
                    move(pipe, list);
                    needsToBeSaved = true;
                    break;
                case "V":
                    displayList(list);
                    break;
                case "C":
                    list.clear();
                    needsToBeSaved = true;
                    break;
                case "O":
                    if (needsToBeSaved) {
                        if (SafeInput.getYNConfirm(pipe, "Unsaved changes. Open anyway?")) {
                            openFile(list);
                            needsToBeSaved = false;
                        }
                    } else {
                        openFile(list);
                        needsToBeSaved = false;
                    }
                    break;
                case "S":
                    saveFile(pipe, list);
                    needsToBeSaved = false;
                    break;
                case "Q":
                    if (needsToBeSaved) {
                        if (SafeInput.getYNConfirm(pipe, "Unsaved changes. Quit anyway?")) {
                            done = true;
                        }
                    } else {
                        done = SafeInput.getYNConfirm(pipe, "Are you sure you want to quit?");
                    }
                    break;
            }
        } while (!done); // FIXED: Linked cleanly to the do block, preventing freezing loops
    }

    private static void displayList(ArrayList<String> list) {
        System.out.println("---------------------------------");
        if (list.isEmpty()) {
            System.out.println("The list is currently empty.");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.printf("%d. %s%n", i + 1, list.get(i));
            }
        }
        System.out.println("---------------------------------");
    }

    private static void add(Scanner p, ArrayList<String> l) {
        l.add(SafeInput.getNonZeroLenString(p, "add item"));
    }

    private static void delete(Scanner p, ArrayList<String> l) {
        if (l.isEmpty()) return;
        int target = SafeInput.getRangedint(p, "delete #", 1, l.size());
        l.remove(target - 1);
    }

    private static void insert(Scanner p, ArrayList<String> l) {
        String item = SafeInput.getNonZeroLenString(p, "insert item");
        int index = l.isEmpty() ? 1 : SafeInput.getRangedint(p, "insert at position #", 1, l.size() + 1);
        l.add(index - 1, item);
    }

    private static void move(Scanner p, ArrayList<String> l) {
        if (l.size() < 2) {
            System.out.println("Need at least 2 items to move.");
            return;
        }
        int from = SafeInput.getRangedint(p, "move item #", 1, l.size()) - 1;
        String item = l.remove(from);
        int to = SafeInput.getRangedint(p, "move to position #", 1, l.size() + 1) - 1;
        l.add(to, item);
    }

    private static void openFile(ArrayList<String> list) {
        JFileChooser chooser = new JFileChooser();
        try {
            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                list.clear();
                currentFile = chooser.getSelectedFile();
                list.addAll(Files.readAllLines(currentFile.toPath()));
                System.out.println("File loaded successfully!");
            }
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }

    // FIXED: Now accurately accepts Scanner and elements to write
    private static void saveFile(Scanner p, ArrayList<String> list) {
        if (currentFile == null) {
            String fileName = SafeInput.getNonZeroLenString(p, "enter filename (e.g. data.txt)");
            if (!fileName.toLowerCase().endsWith(".txt")) {
                fileName += ".txt"; // Appends .txt extension automatically
            }
            currentFile = new File(fileName);
        }

        // FIXED: Added loop mechanism to write lines out to file text
        try (PrintWriter writer = new PrintWriter(currentFile)) {
            for (String item : list) {
                writer.println(item);
            }
            System.out.println("File saved successfully to: " + currentFile.getName());
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}
import java.util.Scanner;
import java.util. ArrayList;
import java.io.*;

public class DataSaver {
    public static void main(String[] args) {

        Scanner pipe = new Scanner(System.in);
        ArrayList<String> records = new ArrayList<>();
        String firstName, lastName, email, ID, record;
        int birthYear;
        boolean done = false;

        do {
            firstName = SafeInput.getNonZeroLenString(pipe, "Enter first name:");
            lastName = SafeInput.getNonZeroLenString(pipe, "Enter last name:");
            ID = String.format("%06d", SafeInput.getRangedint(pipe,"Enter ID number:", 1, 999999));
            email = SafeInput.getNonZeroLenString(pipe, "Enter email:");
            birthYear = SafeInput.getRangedint(pipe, "Enter birth Year", 1000, 9999);

            record = firstName + ", " + lastName + ", " + ID + ", " + email + ", " + birthYear;
            records.add(record);
            done = !SafeInput.getYNConfirm(pipe, "add another record?");

        } while (!done);
        String fileName = SafeInput.getNonZeroLenString(pipe, "Enter filename to save (e.g., data.txt)");
        try (PrintWriter writer = new PrintWriter(new File("src/" + fileName))) {
            for (String r : records) {
                writer.println(r);
            }
            System.out.println("file saved successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }



}
}

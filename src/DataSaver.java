import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class DataSaver {
    public static void main(String[] args) {
        ArrayList<String> records = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        boolean moreData = true;

        System.out.println("===== Data Saver =====");
        System.out.println("Enter records in CSV format.");

        do {
            System.out.println("\n--- New Record ---");
            String firstName = SafeInput.getNonZeroLenString(scanner, "Enter First Name");
            String lastName = SafeInput.getNonZeroLenString(scanner, "Enter Last Name");
            int idNum = SafeInput.getInt(scanner, "Enter ID Number");
            String id = String.format("%06d", idNum);
            String email = SafeInput.getNonZeroLenString(scanner, "Enter Email");
            int yob = SafeInput.getInt(scanner, "Enter Year of Birth");

            String record = String.format("%s, %s, %s, %s, %d",
                    firstName, lastName, id, email, yob);
            records.add(record);

            System.out.println("\nRecord added: " + record);
            moreData = SafeInput.getYNConfirm(scanner, "Do you want to add another record?");
        } while (moreData);

        System.out.println("\n--- Saving Data ---");
        String fileName = SafeInput.getNonZeroLenString(scanner, "Enter the file name (without extension)");
        fileName = fileName + ".csv";

        File outFile = new File(System.getProperty("user.dir") + "/src/" + fileName);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outFile))) {
            for (String rec : records) {
                writer.write(rec);
                writer.newLine();
            }
            System.out.println("\nSuccess! Data saved to:");
            System.out.println(outFile.getAbsolutePath());
            System.out.println("Total records saved: " + records.size());
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}
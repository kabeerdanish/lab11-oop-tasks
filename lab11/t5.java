package lab11;

import java.io.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class t5 {

    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);

        String filePath = System.getProperty("user.home") + "/Desktop/Confidential.txt";
        File file = new File(filePath);

        BufferedWriter writer = new BufferedWriter(new FileWriter(file));
        writer.write("This is a confidential file.");
        writer.close();
        System.out.println("Confidential.txt created successfully.\n");

        System.out.print("Enter your designation (Faculty/Student): ");
        String designation = scanner.nextLine().trim();

        Path path = file.toPath();

        if (designation.equalsIgnoreCase("Faculty")) {
            file.setReadable(true);
            file.setWritable(true);
            file.setExecutable(true);
            System.out.println("\nFaculty detected. RWX permissions granted.");

        } else if (designation.equalsIgnoreCase("Student")) {
            file.setReadable(true);
            file.setWritable(false);
            file.setExecutable(false);
            System.out.println("\nStudent detected. Read-Only permission granted.");

        } else {
            System.out.println("\nUnknown designation. Access Denied. Terminating...");
            System.exit(0);
        }

        System.out.println("\n===Access Rights Status ==");
        System.out.println("File Name  : Confidential.txt");
        System.out.println("Designation: " + designation);
        System.out.println("Can Read   : " + file.canRead());
        System.out.println("Can Write  : " + file.canWrite());
        System.out.println("Can Execute: " + file.canExecute());

        scanner.close();
    }
}

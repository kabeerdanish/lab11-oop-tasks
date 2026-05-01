package lab11;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class t1 {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();

        System.out.println("Enter 5 elements:");
        for (int i = 1; i <= 5; i++) {
            System.out.print("Element " + i + ": ");
            list.add(scn.nextLine());
        }

        String filepth = System.getProperty("user.home") + "/Desktop/mylist.txt";
        File file = new File(filepth);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (String item : list) {
                writer.write(item);
                writer.newLine();
            }
            System.out.println("\nList written to file successfully.");
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }

        System.out.println("\nReading from file:");
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            int count = 1;
            while ((line = reader.readLine()) != null) {
                System.out.println("Element " + count++ + ": " + line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        if (file.delete()) {
            System.out.println("\nFile deleted successfully.");
        } else {
            System.out.println("\nFailed to delete the file.");
        }

        scn.close();
    }
}

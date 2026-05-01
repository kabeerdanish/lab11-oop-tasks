package lab11;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class t2 {
    public static void main(String[] args) throws IOException {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter student full name: ");
        String fulnam = scan.nextLine();

        System.out.print("Enter student ID: ");
        String stdID = scan.nextLine();

        System.out.print("Enter marks obtained in PF Lab: ");
        int pfLabMarks = scan.nextInt();

        System.out.print("Enter marks obtained in PF Theory: ");
        int pfTheoryMarks = scan.nextInt();
        scan.nextLine();

        ArrayList<String> courses = new ArrayList<>();

        System.out.println("\nYou can register to 5 courses (15 credit hours max).");
        System.out.println("Available courses (excluding OOP Lab & OOP Theory):");
        System.out.println("1. Math\n2. English\n3. Physics\n4. Islamiat\n5. Pakistan Studies");

        System.out.print("\nHow many courses do you want to register (leave room for OOP if eligible)? ");
        int numCourses = scan.nextInt();
        scan.nextLine();

        for (int i = 1; i <= numCourses; i++) {
            if (courses.size() >= 5) {
                System.out.println("Maximum course limit reached (15 credit hours).");
                break;
            }
            System.out.print("Enter course " + i + " name: ");
            String course = scan.nextLine();
            courses.add(course);
        }

        if (pfLabMarks >= 50 && pfTheoryMarks >= 50) {
            if (courses.size() < 5) {
                courses.add("OOP Lab");
                System.out.println("OOP Lab added successfully.");
            } else {
                System.out.println("Cannot add OOP Lab: Credit hour limit reached.");
            }

            if (courses.size() < 5) {
                courses.add("OOP Theory");
                System.out.println("OOP Theory added successfully.");
            } else {
                System.out.println("Cannot add OOP Theory: Credit hour limit reached.");
            }
        } else {
            System.out.println("Not eligible for OOP Lab and OOP Theory (PF marks below 50).");
        }

        String filePath = System.getProperty("user.home") + "/Desktop/" + fulnam.replace(" ", "_") + ".txt";
        File file = new File(filePath);

        BufferedWriter writer = new BufferedWriter(new FileWriter(file));
        writer.write("Student Name: " + fulnam);
        writer.newLine();
        writer.write("Student ID: " + stdID);
        writer.newLine();
        writer.write("PF Lab Marks: " + pfLabMarks);
        writer.newLine();
        writer.write("PF Theory Marks: " + pfTheoryMarks);
        writer.newLine();
        writer.write("Total Credit Hours: " + (courses.size() * 3));
        writer.newLine();
        writer.write("Registered Courses:");
        writer.newLine();
        for (int i = 0; i < courses.size(); i++) {
            writer.write("  " + (i + 1) + ". " + courses.get(i) + " (3 Credit Hours)");
            writer.newLine();
        }
        writer.close();

        System.out.println("\n==== Student File Content ==");
        BufferedReader reader = new BufferedReader(new FileReader(file));
        String line;
        while ((line = reader.readLine()) != null) {
            System.out.println(line);
        }
        reader.close();

        scan.close();
    }
}

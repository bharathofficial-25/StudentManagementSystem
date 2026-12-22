
import java.util.*;
import java.io.*;

public class Main {

    static ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        // Load records only once
        LoadStudents();

        boolean running = true;

        while (running) {

            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Update Student");
            System.out.println("3. Delete Student");
            System.out.println("4. View Students");
            System.out.println("5. Exit");

            int choice = readInt(scan, "Enter Your Choice: ");

            switch (choice) {

                case 1:
                    AddStudent(scan);
                    break;

                case 2:
                    UpdateStudent(scan);
                    break;

                case 3:
                    DeleteStudent(scan);
                    break;

                case 4:
                    ViewStudent();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        }

        scan.close();
    }

    // Read integer safely
    public static int readInt(Scanner scan, String message) {

        while (true) {

            System.out.print(message);
            String input = scan.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please Enter a Valid Number!");
            }
        }
    }

    // ADD STUDENT
    public static void AddStudent(Scanner scan) {

        int id = readInt(scan, "Enter Student ID: ");

        // Check duplicate ID
        for (Student s : students) {

            if (s.getId() == id) {
                System.out.println("Student ID Already Exists!");
                return;
            }
        }

        System.out.print("Enter Student Name: ");
        String name = scan.nextLine();

        int age = readInt(scan, "Enter Student Age: ");

        if (age <= 0) {
            System.out.println("Age Must Be Greater Than Zero!");
            return;
        }

        System.out.print("Enter Student Course: ");
        String course = scan.nextLine();

        Student s = new Student(id, name, age, course);

        students.add(s);

        SaveStudents();

        System.out.println("Student Added Successfully!");
    }

    // UPDATE STUDENT
    public static void UpdateStudent(Scanner scan) {

        if (students.isEmpty()) {
            System.out.println("No Students Found!");
            return;
        }

        int id = readInt(scan, "Enter Student ID For Update: ");

        for (Student s : students) {

            if (s.getId() == id) {

                System.out.print("Enter New Name: ");
                String name = scan.nextLine();

                int age = readInt(scan, "Enter New Age: ");

                if (age <= 0) {
                    System.out.println("Invalid Age!");
                    return;
                }

                System.out.print("Enter New Course: ");
                String course = scan.nextLine();

                s.setName(name);
                s.setAge(age);
                s.setCourse(course);

                SaveStudents();

                System.out.println("Updated Successfully!");
                return;
            }
        }

        System.out.println("Student ID Not Found!");
    }

    // DELETE STUDENT
    public static void DeleteStudent(Scanner scan) {

        if (students.isEmpty()) {
            System.out.println("No Students Found!");
            return;
        }

        int id = readInt(scan, "Enter Student ID For Delete: ");

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).getId() == id) {

                students.remove(i);

                SaveStudents();

                System.out.println("Deleted Successfully!");
                return;
            }
        }

        System.out.println("Student ID Not Found!");
    }

    // VIEW STUDENTS
    public static void ViewStudent() {

        if (students.isEmpty()) {
            System.out.println("No Students Found!");
            return;
        }

        System.out.println("\n--------- Student Details ---------");

        for (Student s : students) {
            s.display();
        }
    }

    // SAVE STUDENTS TO FILE
    public static void SaveStudents() {

        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter("students.txt"))) {

            for (Student s : students) {

                bw.write(
                        s.getId() + "," +
                                s.getName() + "," +
                                s.getAge() + "," +
                                s.getCourse()
                );

                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Save Error: " + e.getMessage());
        }
    }

    // LOAD STUDENTS FROM FILE
    public static void LoadStudents() {

        students.clear();

        HashSet<Integer> loadedIds = new HashSet<>();

        try (BufferedReader br = new BufferedReader(
                new FileReader("students.txt"))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length != 4) {
                    continue;
                }

                try {

                    int id = Integer.parseInt(data[0].trim());
                    String name = data[1];
                    int age = Integer.parseInt(data[2].trim());
                    String course = data[3];

                    // Ignore duplicate or invalid records
                    if (id <= 0 || age <= 0 ||
                            name.trim().isEmpty() ||
                            course.trim().isEmpty() ||
                            !loadedIds.add(id)) {
                        continue;
                    }

                    Student s = new Student(id, name, age, course);

                    students.add(s);

                } catch (NumberFormatException e) {
                    System.out.println("Skipping Invalid Record!");
                }
            }

            // Rewrite file with unique valid records
            SaveStudents();

            System.out.println("Student Records Loaded Successfully!");

        } catch (FileNotFoundException e) {

            System.out.println("No Existing File. Creating New File!");

            SaveStudents();

        } catch (IOException e) {

            System.out.println("Load Error: " + e.getMessage());
        }
    }
}


import java.util.*;

public class StuentdentManagement {
        static  int[] id = new int[10];
        static String[] Name = new String[10];
        static int[] Age = new int[10];
        static String[] Course = new String[10];
        static int count = 0;
    public static void main(String[] args) {
        boolean running = true;
        Scanner scan = new Scanner(System.in);


        while (running) {
            System.out.println("$$$$$$$$$$$$$$$$$$$$ Student ManageMent System $$$$$$$$$$$$$$$$$$$$$");
            System.out.println("1. Add");
            System.out.println("2. Update");
            System.out.println("3. Delete");
            System.out.println("4. View");
            System.out.println("5. Exit");

            System.out.println("Enter Your Choice: ");
            int choice = scan.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Add Student");
                    AddStudent(scan);
                    break;

                case 2:
                    System.out.println("Update Student");
                    UpdateStudent(scan);
                    break;

                case 3:
                    System.out.println("Delete Student");
                    DeleteStudent(scan);
                    break;

                case 4:
                    System.out.println("view Student");
                    ViewStudent();
                    break;

                case 5:
                    System.out.println("thank You!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
    public static void AddStudent(Scanner scan){
        if(count == 10){
            System.out.println("Student list is full");
        }
        System.out.println("Enter The Student ID: ");
         id[count] = scan.nextInt();
        System.out.println("Enter The Student Name: ");
         Name[count] = scan.next();
        System.out.println("Enter The Student Age: ");
         Age[count] = scan.nextInt();
        System.out.println("Enter the Student Course: ");
         Course[count] = scan.next();

        count++;
    }

    public static void UpdateStudent(Scanner scan){
        if(count == 0){
            System.out.println("  StudentID Not Founded!  ");
            return;
        }
        System.out.println("Enter The Student ID For Update: ");
        int updateID = scan.nextInt();
        for(int i=0;i<count;i++){
            if (id[i] == updateID) {
                System.out.println("Enter The Student Name: ");
                Name[i] = scan.next();
                System.out.println("Enter The Student Age: ");
                Age[i] = scan.nextInt();
                System.out.println("Enter The Student Course: ");
                Course[i] = scan.next();
                System.out.println(" Update sucessfully! ");
                return;
            }
        }
        System.out.println("  Student ID Not Founded!  ");
    }

    public static void DeleteStudent(Scanner scan){
        if(count == 0){
            System.out.println("  StudentID Not Founded!  ");
            return;
        }
        System.out.println("Enter The Student ID For delete: ");
        int deleteid = scan.nextInt();

        for(int i=0;i<count;i++){
            if(id[i] == deleteid){
                for(int j=i;j<count-1;j++){
                    id[j] = id[j + 1];
                    Name[j] = Name[j + 1];
                    Age[j] = Age[j + 1];
                    Course[j] = Course[j + 1];
                }
                count --;
                System.out.println("  Delete Sucessfully!  ");
                return;
            }
        }
        System.out.println("  Student ID Not Founded!  ");
    }

    public static void ViewStudent(){
        if(count == 0){
            System.out.println("  Student Not founded!  ");
            return;
        }
        for(int i=0;i<count;i++){
            System.out.println("Id "+ id[i] +" Name "+ Name[i] +" Age " + Age[i] + " Course "+ Course[i]);
        }

    }
}

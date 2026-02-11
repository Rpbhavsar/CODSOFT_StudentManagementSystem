import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManagementSystem sms = new StudentManagementSystem();

        while (true) {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Edit Student");
            System.out.println("3. Remove Student");
            System.out.println("4. Search Student");
            System.out.println("5. Display All Students");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice;
            if(sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine();
            } else {
                System.out.println("Invalid input!");
                sc.nextLine();
                continue;
            }

            switch(choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Roll Number: ");
                    int roll = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Grade: ");
                    String grade = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt(); sc.nextLine();

                    if(name.isEmpty() || grade.isEmpty())
                        System.out.println("Fields cannot be empty!");
                    else
                        sms.addStudent(new Student(name, roll, grade, age));
                    break;

                case 2:
                    System.out.print("Enter Roll Number to Edit: ");
                    int editRoll = sc.nextInt(); sc.nextLine();
                    Student s = sms.searchStudent(editRoll);
                    if(s != null) {
                        System.out.print("New Name: "); s.setName(sc.nextLine());
                        System.out.print("New Grade: "); s.setGrade(sc.nextLine());
                        System.out.print("New Age: "); s.setAge(sc.nextInt()); sc.nextLine();
                        System.out.println("Student updated successfully.");
                    } else System.out.println("Student not found.");
                    break;

                case 3:
                    System.out.print("Enter Roll Number to Remove: ");
                    sms.removeStudent(sc.nextInt()); sc.nextLine();
                    break;

                case 4:
                    System.out.print("Enter Roll Number to Search: ");
                    Student found = sms.searchStudent(sc.nextInt()); sc.nextLine();
                    System.out.println(found != null ? found : "Student not found.");
                    break;

                case 5: sms.displayStudents(); break;

                case 6: System.out.println("Exiting..."); System.exit(0);

                default: System.out.println("Invalid choice!"); break;
            }
        }
    }
}

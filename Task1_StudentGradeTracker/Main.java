import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        GradeTracker tracker=new GradeTracker();

        System.out.print("Enter number of students: ");

        int n=sc.nextInt();
        sc.nextLine();

        for(int i=1;i<=n;i++){

            System.out.print("Student Name: ");
            String name=sc.nextLine();

            System.out.print("Marks: ");
            int marks=sc.nextInt();
            sc.nextLine();

            tracker.addStudent(new Student(name,marks));
        }

        tracker.displayReport();

        sc.close();
    }
}
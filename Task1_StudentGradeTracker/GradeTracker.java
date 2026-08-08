import java.util.ArrayList;

public class GradeTracker {

    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
    }

    public void displayReport() {

        if(students.isEmpty()){
            System.out.println("No student data available.");
            return;
        }

        int highest = students.get(0).getMarks();
        int lowest = students.get(0).getMarks();
        int total = 0;

        System.out.println("\n----- Student Report -----");

        for(Student s : students){

            System.out.println(s.getName()+" : "+s.getMarks());

            total += s.getMarks();

            if(s.getMarks()>highest)
                highest=s.getMarks();

            if(s.getMarks()<lowest)
                lowest=s.getMarks();
        }

        double average=(double)total/students.size();

        System.out.println("-------------------------");
        System.out.println("Average = "+average);
        System.out.println("Highest = "+highest);
        System.out.println("Lowest = "+lowest);
    }

}
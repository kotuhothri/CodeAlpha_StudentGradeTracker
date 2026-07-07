import java.util.ArrayList;

public class GradeTracker {

    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(String name, int marks) {
        students.add(new Student(name, marks));
    }

    public void displayReport() {

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        int total = 0;
        int highest = students.get(0).getMarks();
        int lowest = students.get(0).getMarks();

        System.out.println("\n----- Student Report -----");

        for (Student s : students) {

            System.out.println("Name : " + s.getName());
            System.out.println("Marks: " + s.getMarks());

            total += s.getMarks();

            if (s.getMarks() > highest)
                highest = s.getMarks();

            if (s.getMarks() < lowest)
                lowest = s.getMarks();
        }

        double average = (double) total / students.size();

        System.out.println("\nTotal Students : " + students.size());
        System.out.println("Average Marks  : " + average);
        System.out.println("Highest Marks  : " + highest);
        System.out.println("Lowest Marks   : " + lowest);
    }
}
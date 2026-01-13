import java.util.Arrays;

public class Instructor {
    // instance variables (aka state)
    String Professor;
    private double student_GPA;
    int year_taken;
    String[] courses;


    // default constructor
    public Instructor() {
        // default values for instance variables
        Professor = "Professor Grace Hopper";
        student_GPA = 4.0;
        year_taken = 2028;
        courses = new String[10];
    }

    public String toString() {
        return Professor + ": Student GPA: " + student_GPA + ", grad year: "
                + year_taken + ", courses: " + Arrays.toString(courses);
    }
}

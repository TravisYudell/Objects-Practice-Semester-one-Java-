//This is all in chapter eight. Chapter 8.1 to 8.2
/*public class Student {

    //Instance Variables
    String name;
    double GPA;
    int grad_year;

    //defualt constructor   (Ask Profesor parsons what I must do regarding the name below)
    public Student(String n, double gpa int gy){


        //defualt values for instance variables
name = "Grace Hopper";
GPA = 4.0;
grad_year = 2028;
//String[] courses;
        courses = new String[10];

//Goal to make a parameterized constructor
        public Student()
    }
    //accessor method to access gpa
    public double getGPA(){
        return GPA;
    }
// for the to string method it is not a void method, it is a method returning value method where we want to return a string
    //This is also considered an accessor method
    public String toString() {
        return name + ": GPA: " + GPA + ", grad year: " +  grad_year;

    }

    public boolean inOnDeanList() {


        public void setCourses(String c){
            for (int i=0; i<courses.length; i++){
                if(courses[i].equals(null)){
                    courses[i] = c;
                    break;
                }
            }
        }

    }
}
*/
import java.util.*;

public class Student {

    // instance variables (aka state)
    String name;
    private double GPA;
    int grad_year;
    String[] courses;


    // default constructor
    public Student() {
        // default values for instance variables
        name = "Grace Hopper";
        GPA = 4.0;
        grad_year = 2028;
        courses = new String[10];
    }

    // parameterized constructor
    public Student(String n, double gpa, int gy) {
        name = n;
        GPA = gpa;
        grad_year = gy;
        courses = new String[10];
    }

    // accessor method to access GPA
    public double getGPA() {
        return GPA;
    }

    // toString method to output description of student objects
    public String toString() {
        return name + ": GPA: " + GPA + ", grad year: " + grad_year;
    }

    public boolean isOnDeanList() {
        //return GPA >= 3.4;
        if (GPA >= 3.4)
        {
            return true;
        }
        else {
            return false;
        }
    }

    public void setCourses(String c) {
        System.out.println(Arrays.toString(courses));
        for(int i=0; i<courses.length;i++) {
            if(courses[i] == null) {
                courses[i] = c;
                break;
            }
        }
        System.out.println(Arrays.toString(courses));
    }
}
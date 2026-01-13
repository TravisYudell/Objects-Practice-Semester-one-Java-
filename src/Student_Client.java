public class Student_Client {
    public static void main(String[] args) {

Student s1 = new Student();
Student s2 = new Student();
System.out.println(s1);
System.out.println("LALA");
System.out.println(s1.name);
double GPA = s1.getGPA();
System.out.println(s1.getGPA());
//s.1GPA = 1000000000000;
// System.out.println(s1.GPA);
       System.out.println(s2);
       System.out.println(s2.name);
       System.out.println(s2.getGPA());
//boolean result = isOnDeanList();
//Two Options to fix this
        boolean result = s2.isOnDeanList();
       System.out.println(result);
       System.out.println(s1.isOnDeanList());




       Instructor P = new Instructor();
     System.out.println(P.Professor);
    //    System.out.println(P.Student_GPA);
       System.out.println(P.Professor);
    System.out.println(P.Professor);
    }
}

import java.util.ArrayList;

public class Student {
   private String studentID;
   private String name;
   private String program;
   private double cgpa;

   public Student(String studentID, String name, String program, double cgpa) {
       this.studentID = studentID;
       this.name = name;
       this.program = program;
       this.cgpa = cgpa;
   }

   public String getName() { return name; }
   public double getCgpa() { return cgpa; }
}

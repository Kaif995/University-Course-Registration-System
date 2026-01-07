public class GraduateCourse extends Course {

   private double minCGPA;

   public GraduateCourse(String code, String title, int ch, int seats, double minCGPA) {
       super(code, title, ch, seats);
       this.minCGPA = minCGPA;
   }

   @Override
   public boolean validateRegistration(Student student) {
       return student.getCgpa() >= minCGPA;
   }
}

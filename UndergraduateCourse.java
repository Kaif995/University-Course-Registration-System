public class UndergraduateCourse extends Course {

   private boolean isLabCourse;

   public UndergraduateCourse(String code, String title, int ch, int seats, boolean isLabCourse) {
       super(code, title, ch, seats);
       this.isLabCourse = isLabCourse;
   }

   @Override
   public boolean validateRegistration(Student student) {
       return true;
   }
}

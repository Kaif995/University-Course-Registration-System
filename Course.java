public class Course {
   private String courseCode;
   private String courseTitle;
   private int creditHours;
   private int seats;

   public Course(String courseCode, String courseTitle, int creditHours, int seats) {
       this.courseCode = courseCode;
       this.courseTitle = courseTitle;
       this.creditHours = creditHours;
       this.seats = seats;
   }

   public boolean validateRegistration(Student student) {
       return seats > 0;
   }

   public void registerStudent(Student student) {
       if(validateRegistration(student)) {
           seats--;
           System.out.println(student.getName() + " registered in " + courseTitle);
       } else {
           System.out.println("Registration failed!");
       }
   }

   public void dropStudent(Student student) {
       seats++;
       System.out.println(student.getName() + " dropped from " + courseTitle + ". Seats available: " + seats);
   }

   public String getCourseTitle() {
       return courseTitle;
   }

   public int getSeats() {
       return seats;
   }
}

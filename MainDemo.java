public class MainDemo {
    public static void main(String[] args) {
        // Create a student
        Student student1 = new Student("S001", "Kaif Shamim", "Computer Science", 3.8);
        Student student2 = new Student("S002", "Muhammad Shamim", "Electrical Engineering", 2.5);

        // Create courses
        Course generalCourse = new Course("GEN101", "Introduction to Java", 3, 2);
        UndergraduateCourse ugCourse = new UndergraduateCourse("UG201", "Data Structures", 4, 1, false);
        GraduateCourse gradCourse = new GraduateCourse("GR501", "Advanced Algorithms", 3, 1, 3.0);

        System.out.println("--- General Course Registration ---");
        generalCourse.registerStudent(student1); // Kaif  registers
        generalCourse.registerStudent(student2); // Shamim registers (1 seat left)
        generalCourse.registerStudent(student1); // Kaif  tries to register again (should fail if seats are full, but for now it's just reducing seats)

        System.out.println("\n--- Undergraduate Course Registration ---");
        // validateRegistration for UndergraduateCourse always returns true, so any student can register if seats available
        if (ugCourse.validateRegistration(student1)) {
            ugCourse.registerStudent(student1);
        } else {
            System.out.println(student1.getName() + " cannot register for " + ugCourse.getCourseTitle());
        }

        System.out.println("\n--- Graduate Course Registration ---");
        if (gradCourse.validateRegistration(student1)) { // Kaif  has CGPA 3.8, minCGPA 3.0
            gradCourse.registerStudent(student1);
        } else {
            System.out.println(student1.getName() + " cannot register for " + gradCourse.getCourseTitle() + " (CGPA too low)");
        }

        if (gradCourse.validateRegistration(student2)) { // Shamim has CGPA 2.5, minCGPA 3.0
            gradCourse.registerStudent(student2);
        } else {
            System.out.println(student2.getName() + " cannot register for " + gradCourse.getCourseTitle() + " (CGPA too low)");
        }

        System.out.println("\n--- Dropping Student ---");
        System.out.println("General Course seats before drop: " + generalCourse.getSeats());
        generalCourse.dropStudent(student1); // Alice drops the general course
        System.out.println("General Course seats after drop: " + generalCourse.getSeats());

    }
}

public class Main {
    public static void main(String[] args) {
        // Create a student
        Student student = new Student("John Doe", "S12345");
        System.out.println("Student Name: " + student.getName());
        System.out.println("Student ID: " + student.getStudentId());

        // Create a course
        Course course = new Course();
        System.out.println("Is the course full? " + course.isFull());

        // Create a professor
        Professor professor = new Professor();
            professor.assignCourse(student, course);

    }
}
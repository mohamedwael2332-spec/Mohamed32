public class Main {
    public static void main(String[] args) {

        Instructor instructor = new Instructor("Dr. Ahmed", "Computer Science");

        Course course = new Course("Object Oriented Programming", instructor);

        Student student = new Student("Mohamed", 101, course);

        student.displayInfo();
    }
}
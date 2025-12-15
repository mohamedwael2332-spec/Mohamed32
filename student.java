public class Student {
    private String name;
    private int id;
    private Course course;   // LINK

    public Student(String name, int id, Course course) {
        this.name = name;
        this.id = id;
        this.course = course;
    }

    public void displayInfo() {
        System.out.println("Student Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Course: " + course.getCourseName());
        System.out.println("Instructor: " + course.getInstructor().getName());
    }
}
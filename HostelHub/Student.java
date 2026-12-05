
public class Student extends Person {

    private String studentId;

    public Student(String name, String phone, String studentId) {
        super(name, phone);
        this.studentId = studentId;
    }

    public String getStudentId() {
        return studentId;
    }

    @Override
    public void displayInfo() {
        System.out.println("Student Name: " + name);
        System.out.println("Phone: " + phone);
        System.out.println("Student ID: " + studentId);
    }
}
package Module1;

public class Student {
    public static void main(String[] args) {
        Demo d = new Demo(101, "Irshad", 85.50);
        d.display();
        System.out.println("Marks: " + d.getMarks());
        System.out.println("Passed: " + d.isPassed());
    }
}

class Demo {
    private int studentId;
    private String name;
    private double marks;

    Demo(int studentId, String name, double marks) {
        this.studentId = studentId;
        this.name = name;
        this.marks = marks;
    }

    public void display() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }

    public double getMarks() {
        return marks;
    }

    public boolean isPassed() {
        return marks >=40;
    }
}
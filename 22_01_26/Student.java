public class Student {

    private int id;
    private String name;
    private int marks;

    public Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public boolean isPassed() {
        return marks >= 40;
    }

    public void display() {
        System.out.println(id + " " + name + " " + marks + " Passed: " + isPassed());
    }

    public static void main(String[] args) {
        Student s1 = new Student(1, "Rahul", 75);
        Student s2 = new Student(2, "Amit", 35);

        s1.display();
        s2.display();
    }
}

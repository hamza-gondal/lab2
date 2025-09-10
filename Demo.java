class Student {
    private String name;
    private String email;
    private double cgpa;

    Student(String name, String email, double cgpa) {
        this.name = name;
        this.email = email;
        this.cgpa = cgpa;
    }

    public void display() {
        System.out.println(this.name);
        System.out.println(this.email);
        System.out.println(this.cgpa);
    }

    public void getStudent() {
    }
}

public class Demo {
    public static void main(String[] args) {
        Student obj = new Student("Hamza", "hamzashak90@gmail.com", 3.00);
        obj.display();
    }
}

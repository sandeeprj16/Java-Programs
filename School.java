class Student {
    private String name;
    private int age;
    private String grade;

    public Student(String name, int age, String grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGrade() {
        return grade;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }
}

public class School {
    public static void main(String[] args) {
        Student s1 = new Student("Rahul", 15, "10th");

        System.out.println("Student Name: " + s1.getName());
        System.out.println("Student Age: " + s1.getAge());
        System.out.println("Student Grade: " + s1.getGrade());
System.out.println("==============");
        s1.setName("Vishal");
        s1.setAge(16);
        s1.setGrade("11th");

        System.out.println("\n--- After Update ---");
        System.out.println("Student Name: " + s1.getName());
        System.out.println("Student Age: " + s1.getAge());
        System.out.println("Student Grade: " + s1.getGrade());
    }
}

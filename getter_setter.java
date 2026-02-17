class Student{
    private int age;
    private String name;

    public String getName() {
        return name;
    }    
    public void setName(String name){
        this.name=name;
    }
    public int getAge(){
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
}
public class getter_setter {
    public static void main(String[] args) {
        Student s=new Student();
        s.setName("sandeep");
        s.setAge(23);
        System.out.println(s.getName());
        System.out.println(s.getAge());
    }
}

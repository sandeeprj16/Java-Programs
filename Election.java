class Person  {
    String name;
    int age;
    char gender;
    Person(String name,int age,char gender){
        this.name=name;
        this.age=age;
        this.gender=gender;
    }
    void Jankari(){
        System.out.println(name+age+gender);
    }
}
 class Student extends Person{
    int rollno;
    double per;
    String college;
    public Student(String name, int age, char gender, int rollno, double per, String college) {
        super(name, age, gender);
        this.rollno = rollno;
        this.per = per;
        this.college = college;
    }
    void Jankari(){
        System.out.println(name+age+gender+rollno+per+college);
    }
}
class Employee extends Person{
String empid;
double sal;
int deptno;
public Employee(String name, int age, char gender, String empid, double sal, int deptno) {
    super(name, age, gender);
    this.empid = empid;
    this.sal = sal;
    this.deptno = deptno;
}
void Jankari(){
    System.out.println(name+age+gender+empid+sal+deptno);
}
}
class  Government{
void aadharCard(Person p){
    System.out.println(p.name+"will get aadharcard");
}
    void Scholarship(Student s){
        if (s.per>75) {
            System.out.println(s.name+"will get aadhar card");
        }else{
            System.out.println(s.name+"Ladki pe kam dhyan de");
        }
    }
    void taxPayment(Employee e){
        if (e.sal*12>1200000) {
            System.out.println(e.name+"should pay 18% tax");
            System.out.println("tax payable is"+(e.sal*12*0.18+"RS"));
        }else{
            System.out.println("gareeb se tax nahi lete");
        }
    }
}
public class Election {
 public static void main(String[] args) {
    System.out.println("------------------");
    Person p1=new Person("sandeep", 24, 'M');
    Student s1=new Student("nikhil", 18, 'F', 20, 0, "BCOE");
    Employee e1=new Employee("anirudh", 34, 'G', "SRJ2025A34", 1234500, 5);
    Government g1=new Government();

    //Gerneralization method
    g1.aadharCard(p1);g1.aadharCard(s1);g1.aadharCard(e1);
    g1.aadharCard(new Student("rahul", 20, 'f', 43, 45, "rcb1"));

    System.out.println("-------------");
    // specialization method
    g1.Scholarship(s1);
    // g1.Scholarship(p1); // error
    // g1.Scholarship(e1); //error
    System.out.println("---------------");
    
    g1.taxPayment(e1);
    e1.Jankari();
    s1.Jankari();
 }   
}

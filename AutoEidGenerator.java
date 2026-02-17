
public class AutoEidGenerator {
    public static void main(String[] args) {
        Employee e1=new Employee("sandeep", 34500);
        Employee e2=new Employee("vishal", 500);
        Employee e3=new Employee("rahul", 4500);
        e1.Info();
        e2.Info();e3.Info();
    }
}
 class Employee {

    String name;
   final String empid;
    double sal;
    private static int randomnum=500;
    public Employee(String name,  double sal) {
        this.name = name;
        this.empid = "2016ACC"+randomnum;
        this.sal = sal;
    }
    void Info(){
        System.out.println(name+empid+sal);
    }

    


}
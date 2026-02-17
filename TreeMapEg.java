import java.util.*;

class Person{
    String name; int age; char gen; String dob;

    public Person(String name, int age, char gen, String dob) {
        this.name = name;
        this.age = age;
        this.gen = gen;
        this.dob = dob;
    }
    
            @Override
             public String toString(){
                return "name is "+name+"dob is "+dob;
    }
    
    
}
public class TreeMapEg {
    public static void main(String[] args) {
        
        Person p1=new Person("sandeep", 24, 'M', "16 oct");
        Person p2=new Person("rahul", 22, 'O', "30 feb");

        TreeMap<Integer,Person> t1=new TreeMap<Integer,Person>();

        t1.put(200,p1);
        t1.put(230, new Person("rahul", 22, 'O', "30 feb"));

        Set <Integer> s1=t1.keySet();
            
        for(Integer i:s1){
            System.out.println(i+"------>"+t1.get(i));
        }
        
    }

    
}

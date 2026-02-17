import java.util.*;

class Employee {
    String name;
    int id;
    char gen;

    public Employee(String name, int id, char gen) {
        this.name = name;
        this.id = id;
        this.gen = gen;
    }

    @Override
    public String toString() {
        return "name is " + name + ", gender is " + gen + ", eid is " + id;
    }
}

public class TreeMapEg2 {
    public static void main(String[] args) {

        Employee e1 = new Employee("sandy", 22, 'm');
          Employee e2 = new Employee("sita", 42, 'f');

        TreeMap<Integer, Employee> t1 = new TreeMap<>();

        // ✅ Correct: add employee to the map
        t1.put(22, e1);
        t1.put(43, e2);

        // ✅ Use a different variable name for the key set
        Set<Integer> keys = t1.keySet();

        for (Integer i : keys) {
            System.out.println(i + " ---> " + t1.get(i));
        }
    }
}

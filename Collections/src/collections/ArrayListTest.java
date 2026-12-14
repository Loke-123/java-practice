
package collections;

import java.util.ArrayList;

public class ArrayListTest {

    public static void main(String[] args) {

        ArrayList<Object> li = new ArrayList<>();

        li.add(10);
        li.add(2.5);
        li.add("false");
        li.add("hello");
        li.add(new Employee("SIRI", 28));

        li.add(1, 50);
        li.add(3, "Mango");
        li.set(3, "sweet");
        li.add(2, 50);
        li.remove(2);

        System.out.println(li);
        System.out.println(li.size());
        System.out.println(li.get(2));

        ArrayList<Object> a2 = new ArrayList<>();

        System.out.println(a2.isEmpty());
        System.out.println(li.contains("Java"));
        System.out.println(li.indexOf("Java"));
        System.out.println(li.lastIndexOf("Java"));

        a2.addAll(li);
        System.out.println(a2);

        li.clear();

        System.out.println(li);
        System.out.println(li.isEmpty());
        System.out.println(li.size());

        ArrayList<Integer> number = new ArrayList<>();
        number.add(10);

        ArrayList<Employee> employee = new ArrayList<>();

        employee.add(new Employee("FLM", 24));
        employee.add(new Employee("Edutech", 27));

        System.out.println(employee.get(0));
    }
}

class Employee {

    String name;
    int age;

    public Employee(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Employee [name=" + name + ", age=" + age + "]";
    }
}

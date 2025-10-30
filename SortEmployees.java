import java.util.*;

class Employee {
    String name;
    int age;
    double salary;

    Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    public String toString() {
        return name + " - Age: " + age + ", Salary: " + salary;
    }
}

public class SortEmployees {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee("Amit", 28, 55000),
            new Employee("Riya", 24, 48000),
            new Employee("Sanjay", 35, 75000)
        );

        System.out.println("Sorted by Name:");
        employees.stream()
                 .sorted((e1, e2) -> e1.name.compareTo(e2.name))
                 .forEach(System.out::println);

        System.out.println("\nSorted by Age:");
        employees.stream()
                 .sorted((e1, e2) -> e1.age - e2.age)
                 .forEach(System.out::println);

        System.out.println("\nSorted by Salary:");
        employees.stream()
                 .sorted((e1, e2) -> Double.compare(e1.salary, e2.salary))
                 .forEach(System.out::println);
    }
}

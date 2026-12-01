import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

class Employee{
    String name;
    int id;
    double salary;

    Employee(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Employee{" + "name=" + name + ", id=" + id + ", salary=" + salary + '}';
    }
}
public class Main {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee("Paras", 1, 100000));
        employees.add(new Employee("Parag", 2, 5000));
        employees.add(new Employee("Solomon", 3, 1000000));
        employees.add(new Employee("Yahya", 4, 4000));

        Predicate<Employee> salaryFilter = emp -> emp.getSalary() > 40000;

        Function<Employee, String> upperCase = emp -> emp.getName().toUpperCase();

        Consumer <Employee> displayAll = emp -> System.out.println(emp.toString());

        Supplier <String> defaultName = () -> "Guest Employee";


        //Execution
//        employees.forEach(displayAll);
//
        employees.stream().filter(salaryFilter).forEach(displayAll);

//        employees.stream().map(upperCase).forEach(name ->  System.out.println(name));

//          System.out.println(defaultName.get());

//          employees.stream().map(Employee::getName).forEach(System.out::println);
    }
}

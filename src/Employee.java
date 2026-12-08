import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Employee
{
    int id;
    String name;
    double salary;
    Employee(int id, String name, double salary)
    {
        this.salary=salary;
        this.id=id;
        this.name=name;

    }
    public static void main(String[] args) {
        List<Employee> employee = Arrays.asList(
                new Employee(1, "Raju", 4000),
                new Employee(2, "Narendra", 3000),
                new Employee(3, "Aravind", 1000));
        Predicate<Employee> e=i->i.salary>1000;

        employee.stream().filter(e).forEach(emp->System.out.println(emp.name+" "+emp.salary));

    }
}


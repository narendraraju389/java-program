import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class EmployeeFunction
{
    int id;
    String name;
    double salary;
    EmployeeFunction(int id,String name, double salary)
    {
        this.id=id;
        this.name=name;
        this.salary=salary;
    }
    public static void main(String[] args)
    {
        List<EmployeeFunction> employee= Arrays.asList(
                new EmployeeFunction(1,"narendra",10000),
                new EmployeeFunction(2,"raju",20000),
                new EmployeeFunction(3,"narendra",50000)
        );

        Function<EmployeeFunction,Double> e=emp->emp.salary;
        employee.stream().map(e).forEach(emp1 -> System.out.println(emp1));

    }

}

import java.util.List;

public class EmployeeDataAnalyzer {
    public  static  void main(String[] args)
    {
        EmployeeManager employeeManager = new EmployeeManager();

        employeeManager.addEmpolyee(new Employee(1,"Srujan","cse",120000.00));
        employeeManager.addEmpolyee(new Employee(2,"vamshi","csd",125000.00));
        employeeManager.addEmpolyee(new Employee(3,"Sonu","ece",130000.00));
        employeeManager.addEmpolyee(new Employee(4,"Sweety","eee",140000.90));


        Thread p1 = new EmployeeProcessor(employeeManager,1);
        Thread p2 = new EmployeeProcessor(employeeManager,2);
        Thread p3 = new EmployeeProcessor(employeeManager,5);


        p1.start();
        p2.start();
        p3.start();


        try {
            p1.join();
            p2.join();
            p3.join();
        }
        catch (Exception e)
        {
            System.out.println(e.getMessage());
        }


        System.out.println("the salary greater than the 70000.0");
        List<Employee> res = employeeManager.filterBySalary(70000.0);
        res.forEach(System.out::println);

        System.out.println("the salary in sorted order");
        List<Employee> lo = employeeManager.sortEmployeeSalary();
        lo.forEach(System.out::println);
    }

}

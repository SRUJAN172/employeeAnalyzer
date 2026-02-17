import java.util.Optional;
import java.util.SplittableRandom;

public class Employee {

    private  int id;
    private  String ename;
    private  String department;
    private  double salary;


    Employee(int id,String ename,String department,double salary)
    {
        this.id = id;
        this.ename = ename;
        this.department = department;
        this.salary = salary;
    }



    public int getId()
    {
        return id;
    }

    public  String getEname(){
        return  ename;
    }

    public String getDepartment(){
        return  department;
    }

    public Optional<Double> getSalary(){
        return  Optional.ofNullable(salary);
    }

    @Override
    public String toString()
    {
        return "Employee{id=" + id + ", name='" + ename + "', department='" + department + "', salary=" + salary + '}';
    }









}


public class SalesManager {

    int id;
    String name;
    double salary;
    int incentive;
    int target;

    SalesManager()
    {
        id=101;
        name="Vaibhav";
        salary=50000;
        incentive=5000;
        target=100;
    }

    SalesManager(int id,String name,double salary,int incentive,int target)
    {
        this.id=id;
        this.name=name;
        this.salary=salary;
        this.incentive=incentive;
        this.target=target;
    }

    void setId(int id)
    {
        this.id=id;
    }

    int getId()
    {
        return id;
    }

    void setName(String name)
    {
        this.name=name;
    }

    String getName()
    {
        return name;
    }

    void setSalary(double salary)
    {
        this.salary=salary;
    }

    double getSalary()
    {
        return salary;
    }

    void setIncentive(int incentive)
    {
        this.incentive=incentive;
    }

    int getIncentive()
    {
        return incentive;
    }

    void setTarget(int target)
    {
        this.target=target;
    }

    int getTarget()
    {
        return target;
    }

    void display()
    {
        System.out.println("ID: "+id);
        System.out.println("Name: "+name);
        System.out.println("Salary: "+salary);
        System.out.println("Incentive: "+incentive);
        System.out.println("Target: "+target);
    }

    public String toString()
    {
        return id+" "+name+" "+salary+" "+incentive+" "+target;
    }
}

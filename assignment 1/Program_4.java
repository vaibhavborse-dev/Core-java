
public class Admin {

    int id;
    String name;
    double salary;
    int allowance;

    Admin()
    {
        id=102;
        name="Rahul";
        salary=40000;
        allowance=10000;
    }

    Admin(int id,String name,double salary,int allowance)
    {
        this.id=id;
        this.name=name;
        this.salary=salary;
        this.allowance=allowance;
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

    void setAllowance(int allowance)
    {
        this.allowance=allowance;
    }

    int getAllowance()
    {
        return allowance;
    }

    void display()
    {
        System.out.println("ID: "+id);
        System.out.println("Name: "+name);
        System.out.println("Salary: "+salary);
        System.out.println("Allowance: "+allowance);
    }

    public String toString()
    {
        return id+" "+name+" "+salary+" "+allowance;
    }
}

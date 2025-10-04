class Employee
{
    String name;
    int age;
    String address;
    int salary;
    int phonenumber;
    Employee(String n,int a,String add,int sal,int pno)
    {
        name=n;
        age=a;
        address=add;
        salary=sal;
        phonenumber=pno;
    }
    void display()
    {
        System.out.println("name:"+name);
        System.out.println("age:"+age);
        System.out.println("address:"+address);
        System.out.println("phone number:"+phonenumber);
    }
    void printSalary()
    {
        System.out.println("salary"+salary);
    }
}
class Officer extends Employee
{
    String Specialization;
    Officer(String n,int a,String add,int sal,int pno,String sp)
    {
        super(n,a,add,sal,pno);
        Specialization=sp;

    }
    void OfficerDetails()
    {
        display();
        System.out.println("specialization"+Specialization);
        printSalary();
    }
}
class Manager extends Employee
{
        String Department;
        Manager(String n,int a,String add,int sal,int pno,String dp)
        {
            super(n,a,add,sal,pno);
            Department=dp;
        }
        void ManagerDetails()
        {
            display();
            System.out.println("department:"+Department);
            printSalary();
        }
}
class Inheritance
{
    public static void main(String args[])
    {
        Officer o=new Officer("Ashwin",20,"qwer",20000,1234,"frontend");
        Manager m=new Manager("raj",12,"wel",10000,2345,"backend");
        o.OfficerDetails();
        System.out.println("-------------------------------------------------------------------------------------------");
        m.ManagerDetails();
    }
}
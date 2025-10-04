
import java.util.*;
class Student1
{
    String name;
    int id;
}
public class TestStudent1
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        Student1 s1=new Student1();
        Student1 s2=new Student1();
        System.out.println("enter the name of the first student");
        s1.name=sc.next();
        System.out.println("enter the id of the fisrt student");
        s1.id=sc.nextInt();
        System.out.println("enter the name of the second student");
        s2.name=sc.next();
        System.out.println("enter the id of the second student" );
        s2.id=sc.nextInt();
        System.out.println("the id and name of the first student is\n"+s1.id+" " +s1.name);
        System.out.println("the id and name of the second student is\n"+s2.id+" " +s2.name);

    }
}
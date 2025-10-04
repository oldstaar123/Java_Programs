
class Student5
{
    String name;
    int id;
    Student5(int i,String n)
    {
        id=i;
        name=n;
    }
    void display()
    {
        System.out.println("student id:"+id+" "+"name:"+name  );
    }
}
public class TestStudent5
{
    public static void main(String args[])
    {
        Student5 s1=new Student5(123,"ash");
        Student5 s2=new Student5(111,"asd");
        s1.display();
        s2.display();
    }
}


public class MethodOverloadDemo 
{
    double a;
    void CalculateArea(int x,int y)
    {
        a=x*y;
        System.out.println("The area of the rectangle:"+a);
    }
    void CalculateArea(float x,float y)
    {
        a=0.5*x*y;
        System.out.println("The area of the triangle:"+a);
    }
    void CalculateArea(double r)
    {
        a=3.14*r*r;
        System.out.println("The area of the circle:"+a);
    }


public static void main(String args[])
{
    MethodOverloadDemo AreaOverload=new  MethodOverloadDemo();
    AreaOverload.CalculateArea(5,10);
    AreaOverload.CalculateArea(2.0f,3.0f);
     AreaOverload.CalculateArea(7.00);
}  
}   

import java.util.*;
class Numbers
{
void NumberSum(int a,int b)
{
int c=a+b;
System.out.println("Sum is :"+c);
}
void NumberSum(float a,float b,float c)
{
float d=a+b+c;
System.out.println("Sum is:"+d);
}
void NumberSum(double a,double b)
{
double c=a+b;
System.out.println("Sum is :"+c);
}
public static void main(String args[])
{
Numbers ob=new Numbers();
ob.NumberSum(2,7);
ob.NumberSum(3.0f,4.0f,2.0f);
ob.NumberSum(5.00,3.00);
}
}

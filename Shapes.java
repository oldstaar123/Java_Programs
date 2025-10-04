
class Shapes
{
    double a;
    void calculateArea(int x,int y)
    {
        a=x*y;
        System.out.println("the area of the rectangle:"+a);
    }
    void calculateArea(float b,float h)
    {
        a=0.5*b*h;
        System.out.println("the area of the triangle:"+a);
    }
    void calculateArea(double r)
    {
        a=3.14*r*r;
        System.out.println("the area of the circle:"+a);
    }
    public static void main(String args[])
    {
        Shapes area=new Shapes();
        area.calculateArea(2,7);
        area.calculateArea(3.0f,2.0f);
        area.calculateArea(3.00);
    }
}
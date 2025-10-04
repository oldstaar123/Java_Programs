import java.awt.*;
public class Smiley extends Frame
{
    public Smiley()
    {
        setSize(400,500);
        setVisible(true);
    }
    public void paint(Graphics g)
    {
        g.setColor(Color.YELLOW);
        g.fillOval(50,50,200,200);
        g.setColor(Color.BLACK);
        g.fillOval(95,105,30,30);
        g.fillOval(175,105,30,30);
        g.fillOval(90,150,120,60);
        g.setColor(Color.YELLOW);
        g.fillRect(90,150,140,30);
        g.fillOval(90,160,140,40);


    }
    public static void main(String args[])
    {
        Smiley awtGraphicsDemo=new Smiley();
    }
}
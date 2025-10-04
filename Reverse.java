import javax.swing.*;
import java.awt.event.*;

public class Reverse implements ActionListener
{
JFrame f;
JLabel l1,l2,l3;
JTextField t1,t2,t3;
JButton b;
Reverse()
{
f=new JFrame("number sequence");
l1=new JLabel("input");
l2=new JLabel("next");
l3=new JLabel("previous");
t1=new  JTextField();
t2=new  JTextField();
t3=new JTextField();
b=new JButton("enter");
l1.setBounds(50,70,100,70);
l2.setBounds(50,170,50,80);
l3.setBounds(50,150,35,60);
t1.setBounds(100,70,100,20);
t2.setBounds(100,170,100,20);
t3.setBounds(100,200,100,20);
b.setBounds(100,250,100,50);
b.addActionListener(this);
t1.addActionListener(this);
t2.setEditable(false);
t3.setEditable(false);
f.add(l1);
f.add(l2);
f.add(l3);
f.add(t1);
f.add(t2);
f.add(t3);
f.add(b);
f.setLayout(null);
f.setSize(400,400);
f.setVisible(true);

}
public void actionPerformed(ActionEvent e)
{
String s1=t1.getText();

int a=Integer.parseInt(s1);
JButton btn = (JButton)e.getSource();
          if (btn == b)
          {
               String  f = t1.getText();
               int s=Integer.parseInt(f);
               s=s+1;
               t2.setText(Integer.toString(s));
                a=Integer.parseInt(f);
               a=a-1;
               t3.setText(Integer.toString(a));  
          }

}
public static void main(String args[])
{
new Reverse();
}
}


import java.util.Random;
class RandomThread extends Thread
{
    public void run()
    {
        Random random=new Random();
        for(int i=1;i<=4;i++)
        {
            int randomInteger=random.nextInt(100); /*this is to create first thread */
            System.out.println("The generated number is:"+randomInteger);
            if((randomInteger%2)==0)
            {
                SquareThread sthread=new SquareThread(randomInteger);/*this is to create second thread that is even */
                sthread.start();
            }
            else{
                CubeThread cthread=new CubeThread(randomInteger);/*this to create third thread which is odd */
                cthread.start();
            }
            try
            {
                Thread.sleep(1000);
            }
            catch(InterruptedException ex)
            {
                System.out.println(ex);
            }

        }
    }
}
class SquareThread extends Thread
{
    int number;
    SquareThread(int randomInteger)
    {
        number=randomInteger;
    }
    public void run()
    {
        System.out.println("Square of"+number+"is"+(number*number));
    }
}
class CubeThread extends Thread
{
    int number;
    CubeThread(int randomInteger)
    {
        number=randomInteger;
    }
    public void run()
    {
        System.out.println("Cube of"+number+":"+(number*number*number));
    }
}
public class MultiThreading
{
    public static void main(String args[])
    {
        RandomThread rn=new RandomThread();
        rn.start();
    }
}
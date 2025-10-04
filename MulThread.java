class EvenThread extends Thread
{
    public void run()
    {
        try
        {
            for(int i=50;i<=75;i=i+2)
            {
                System.out.println("Eventhread:"+i);
                Thread.sleep(1000);
            }
      
        }
        catch(InterruptedException ex)
        {
            System.out.println(ex);
        }
    }
}
class OddThread extends Thread
{
    public void run()
    {
        try
        {
            for(int i=51;i<=75;i=i+2)
            {
                System.out.println("Oddthread:"+i);
                Thread.sleep(1000);
            }
        }
        catch(InterruptedException ex)
        {
            System.out.println(ex);
        }
    }
}
public class MulThread
{
    public static void main(String args[])
    {
        EvenThread eThread=new EvenThread();
        eThread.start();
        OddThread oThread=new OddThread();
        
        oThread.start();
    }
}
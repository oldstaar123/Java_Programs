
class EvenThread extends Thread
{
    public void run()
    {
        try{
            for(int i=2;i<=100;i=i+2)
            {
                System.out.println("eventhread"+i);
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
            for(int i=1;i<=10;i=i+2)
            {
                System.out.println("oddthread:"+i);
                Thread.sleep(1000);
            }

        }
        catch(InterruptedException ex)
        {
            System.out.println(ex);
        }
    }
}
class MainThread
{
        public static void main(String args[])
        {
            EvenThread e=new EvenThread();
            e.start();
            OddThread o=new OddThread();
            o.start();
        }
 }
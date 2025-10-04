import java.io.*;
class Exception
{
    void testmethod(int n) throws IOException,ArithmeticException
    {
        if(n==1)
        {
            throw new IOException("IO Exception occured");
        }
        else
        {
            throw new ArithmeticException("ArithmenticException occeured");
        }
    } 
}
public class TestException
{
    public static void main(String args[])
    {
    try
    {
        Exception ex=new Exception();
        ex.testmethod(1);
    }
    catch(IOException io)
    {
        System.out.println(io);
    }
    catch(ArithmeticException ae)
    {
        System.out.println("ae");
    }
    finally
    {
        System.out.println("finally block");
    }
    System.out.println("rest of the program continues...");
    }
}
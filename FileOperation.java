import java.io.*;
public class FileOperation
{
    public static void main(String args[]) throws IOException
    {
        File fin=new File("C:/Users/Ashwin V Menon/Desktop/java programs/input.txt");
        FileReader r=new FileReader(fin);
        char s[]=new char[(int)fin.length()];
        r.read(s);
        File fout=new File("C:/Users/Ashwin V Menon/Desktop/java programs/output.txt");
        FileWriter w=new FileWriter(fout);
        w.write(s);
        w.flush();
        System.out.println("datasuccessfully written in speciefied file");

    }
}

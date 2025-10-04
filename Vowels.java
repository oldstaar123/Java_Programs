import java.util.*;
public class Vowels
{
    public static void main(String args[])
    {
        System.out.println("enter the string:");
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        str=str.toLowerCase();
        int count =0;
        for(int i=0;i<str.length();i++)
        {
            if(str.charAt(i)=='a'||str.charAt(i)=='e'||str.charAt(i)=='i'||str.charAt(i)=='o'||str.charAt(i)=='u')
            {
                count++;
            }
        }
        System.out.println("total number of vowels:"+count);
        String words[]= str.split(" ");
        String reversedString="";
        for(int i=0;i<words.length;i++)
        {
            String word=words[i];
            String reverseWord="";
            for(int j=word.length()-1;j>=0;j--)
            {
                reverseWord=reverseWord+word.charAt(j);

            }
            reversedString=reversedString+reverseWord+"";

        }
        System.out.println("reversed string: "+reversedString);

    }
}
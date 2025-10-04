import java.util.*;
public class Palindrome 
{
    public static void main(String args[])
    {
        String word;
        boolean isPalindrome=true;
        Scanner n=new Scanner(System.in);
        System.out.println("Enter the string:");
        word=n.nextLine();
        String copy=word;
        word=word.toLowerCase();
        int l=word.length();
        for(int i=0;i<(l/2);i++)
        {
            if(word.charAt(i)!=word.charAt(l-i-1))
            {
                isPalindrome=false;
                break;
            }
            
        }
        if(isPalindrome)
        {
            System.out.println("is a palindrome:");
        }
        else{
            System.out.println("not a palindrome");
        }
    }
    
}

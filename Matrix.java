import java.util.*;
public class Matrix
{
    public static void main(String args[])
    {
        int a[][]=new int[20][20];
        int b[][]=new int[20][20];
        int r[][]=new int[20][20];
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of rows and columns of the first matrix:");
        int r1=sc.nextInt();
        int c1=sc.nextInt();
        System.out.println("enter the elements of the first matrix:");
        for(int i=0;i<r1;i++)
        {
            for(int j=0;j<c1;j++)
            {
                a[i][j]=sc.nextInt();
            }
        }
        System.out.println("enter the number of rows and columns of the second matrix:");
        int r2=sc.nextInt();
        int c2=sc.nextInt();
        System.out.println("enter the elements of the second matrix:");
        for(int i=0;i<r2;i++)
        {
            for(int j=0;j<c2;j++)
            {
                b[i][j]=sc.nextInt();
            }
        }
        if(c1==c2)
        {
            for(int i=0;i<r1;i++)
            {
                for(int j=0;j<c2;j++)
                {
                    r[i][j]=0;
                    for(int k=0;k<c1;k++)
                    {
                        r[i][j]=r[i][j]+a[i][k]*b[k][j];
                    }
                }
            }
            System.out.println("resultant matrix:");
            for(int i=0;i<r1;i++)
            {
                for(int j=0;j<c2;j++)
                {
                    System.out.print(r[i][j]+" ");
                }
                System.out.println();

            }

            
        }
        else
        {
            System.out.println("matrix multiplication not possible:");
        }
        int transpose[][]=new int[20][20];
        for(int i=0;i<c2;i++)
        {
            for(int j=0;j<r1;j++)
            {
                transpose[i][j]=r[j][i];
            }
        }
        System.out.println("the transpose of the resultant:");
        for(int i=0;i<c2;i++)
        {
            for(int j=0;j<r1;j++)
            {
                System.out.print(transpose[i][j]+" ");
            }
            System.out.println();
        }

    }
}

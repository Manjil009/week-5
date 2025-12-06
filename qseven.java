import java.util.Scanner;

/**
 * Write a description of class qseven here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class qseven
{
    public static void main(String [] args){
        While (ch="Y")
        {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first number");
        int n=sc.nextInt();
        System.out.println("Enter second numer");
        int a=sc.nextInt();
        System.out.println("press A for addition");
        System.out.println("press B for subtraction");
        System.out.println("press C for multiplication");
        System.out.println("press D for division");
        String arith=sc.next();
        switch (arith)
        {
            case "A": int r=n+a; System.out.println("The sum is:"+r); break;
            case "B":  r =n-a; System.out.println("The difference is:"+r); break;
            case "C":  r =n*a; System.out.println("The product is:"+r); break;
            case "D":  r =n/a; System.out.println("The division is:"+r); break;
            default:
                System.out.println("Invalid arithematic");  }
        }
        System.out.println("Do you want to continue?(Y/N)");
        String ch=sc.next();
        if(ch=="N")
        {
          System.out.println("Thank you! have a good day");
        }
    }
}

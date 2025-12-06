import java.util.Scanner;

public class FixedDeposiNIB
{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        char con;
        double p=0;
        int t=0;
       do{ 
           if( p>=1000.00 &&  t<=60 )
           System.out.println("---Fixed Deposit Calculator---");
        System.out.println("Enter Principal:");
         p=sc.nextDouble();
        System.out.println("Enter Time(in months format like 1year=12months");
         t=sc.nextInt();
        System.out.println("Enter Rate:");
        double r=sc.nextDouble();
        if(t<=5 && p>=1000.00)
        {
        double I=(p*t*r)/100;
        double monthlyrate=(r/100.0)/12.0;
        double maturityamt=p * Math.pow((1 + monthlyrate),t);
        double feerate=0.005;
        double feeamt=p*feerate;
        double finalamt=maturityamt-feeamt;
        System.out.println("------------------Calculation Details---------------");
        System.out.println("Principal:"+p+"Annual Rate:"+r+"Duration"+t+"/months");
        System.out.println("-----------------------------------------------------");
        System.out.println("Maturity Amount:Rs."+maturityamt);
        System.out.println("Processing Amount:Rs."+feeamt);
        System.out.println("Final Amount:Rs."+finalamt);
        System.out.println("-----------------------------------------------------");
        
        
    }
    else
    {
        System.out.println("sorry something is invalid in here");
    }
System.out.println("Do you want to Calculate Again?");
 con=sc.next().charAt(0);
}while(con=='Y' || con=='y');
        
    }
}
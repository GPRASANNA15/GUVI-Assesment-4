package code.assignment4.Q3;

import java.util.Scanner;

public class weeks {
    String week[]={"Sunday","Monday","Tuesday","Wednesday","Thursday","Friday","Saturday"};
    Scanner in=new Scanner(System.in);
    int n;
    void calcDays()
    {
        System.out.println("enter the Number of the day:0-6");
        n=in.nextInt();
        try{
            System.out.println(week[n]);
        }catch (ArrayIndexOutOfBoundsException e)
        {
            System.out.println("Weeks value starts from 0 and till 6.Invalid Choice");
        }
    }

    public static void main(String[] args) {
        weeks obj=new weeks();
        Scanner in=new Scanner(System.in);
        String ch;
        do {
            obj.calcDays();
            System.out.println("Do You Want to Retreive the Day again:yes|no");
            ch=in.next();
        }while(ch.equalsIgnoreCase("yes"));
    }

}

import java.util.Scanner;

public class compoundInterestCalc
{
    public static void main(String [] args)
    {
        //this is lesson 11 and this is a compound interest calc this is a project

        Scanner UserInput = new Scanner (System.in);

        double principle;
        double rate;
        int timesCompounded;
        int years;
        double amount;

        System.out.print("Enter the principle amount: ");
        principle = UserInput.nextDouble();

        System.out.print("Enter the interest rate (in %): ");
        rate = UserInput.nextDouble() / 100;

        System.out.print("Enter the number of times compounded per year: ");
        timesCompounded = UserInput.nextInt();

        System.out.print("Enter the # of years: ");
        years = UserInput.nextInt();

        amount = principle * Math.pow((1+ rate / timesCompounded ), timesCompounded * years);

        //System.out.println("\n the amount after " + years + " year/s is $" + amount);
        System.out.printf("\n the amount after %d year/s is $%.2f",years, amount);

        UserInput.close();
    }

}

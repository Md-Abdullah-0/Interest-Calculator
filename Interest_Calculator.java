import java.util.Scanner;
public class Interest_Calculator 
{
    public static void main(String[] args)
    {
        Scanner input=new Scanner(System.in);
        System.out.print("=========================\n" + 
                        "=   Interest Calculator =\n" + 
                        "=========================\n"
        +"1.Simple Interest\n"
        +"2.Compound Interest\n\n"
        +"Enter 1 or 2 : ");
        int co=input.nextInt();
         System.out.println();
        if(co==1)
        {
            System.out.println("Simple Interest:");
            System.out.println("Please provide these 3 values:");
            System.out.print("\nPrincipal: ");
            float p=input.nextFloat();
            System.out.print("Annual Interest Rate: ");
            float r=input.nextFloat();
            System.out.print("Time: ");
            float t=input.nextFloat();
            float i=(p*r*t)/100;
            System.out.println("\n========== RESULT ==========");
            System.out.printf("Interest: %.2f%n", i);
            System.out.printf("Total Amount: %.2f%n", (i+p));
            System.out.println("\n============================");
        }
        else if(co==2)
        {
            System.out.println("Compound Interest");
            System.out.println("Please provide these 3 values:");
            System.out.print("\nPrincipal: ");
            float p=input.nextFloat();
            System.out.print("Annual Interest Rate: ");
            float r=input.nextFloat();
            System.out.print("Time: ");
            float t=input.nextFloat();
            double a = p*Math.pow(1 + (r / 100), t);
            double ci = a - p;
            System.out.println("\n========== RESULT ==========");
            System.out.printf("Interest: %.2f%n", ci);
            System.out.printf("Total Amount: %.2f%n", a);
            System.out.println("\n============================");
        }
        else
        {
            System.out.println("Invalid Input");
        }
        input.close();
    }
}
    

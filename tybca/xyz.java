package tybca;

public class xyz
{
    public void accept(int a, int b, int c)
    {

        if (a < b && a <c)
        {
            System.out.println("\nGreatest number is A = " + a);
        }
        else if (b <a && b < c)
        {
            System.out.println("\nGreatest number is B = " + b);
        }
        else if (c < a && c < b)
        {
            System.out.println("\nGreatest number is C = " + c);
        }
        else
        {
            System.out.println("\nTwo or more numbers are equal and greatest.");
        }
    }
}

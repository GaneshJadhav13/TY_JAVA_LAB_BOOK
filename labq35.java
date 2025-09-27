/*35	Write a java program to create one package that accept the three numbers from main function and display the minimum value from that three
numbers.*/
import java.io.*;
import tybca.xyz;

class labq35
{
    public static void main(String args[])
    {
        int a1 = 0, a2 = 0, a3 = 0;

        try
        {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

            System.out.print("Enter num1: ");
            a1 = Integer.parseInt(br.readLine());

            System.out.print("Enter num2: ");
            a2 = Integer.parseInt(br.readLine());

            System.out.print("Enter num3: ");
            a3 = Integer.parseInt(br.readLine());
        }
        catch (Exception e)
        {
            System.out.println(e);
        }

        xyz z = new xyz();
        z.accept(a1, a2, a3);
    }
}

/*24) Write a java program to accept the two dimensional array from user and display that array on
the command prompt and also print all the diagonal elements from that array on the command prompt
*/
import java.io.*;

class xyz
{
	int r=0;
	int c=0;

	int cl=0;
	int rl=0;

	public xyz()
	{
		try
		{
			BufferedReader br=new BufferedReader (new InputStreamReader(System.in));

			System.out.println("\n Enter Row Lines:");
			rl=Integer.parseInt(br.readLine());

			System.out.println("\n Enter col Lines:");
			cl=Integer.parseInt(br.readLine());

			int a[][]=new int [rl][cl];

			// Accept array values

			for(r=0;r<rl;r++)
			{
				for(c=0;c<cl;c++)
				{
					System.out.println("\n Enter values at "+r+" and "+c+" :");
					a[r][c]=Integer.parseInt(br.readLine());

				}
			}


		System.out.println("\n Orignal Array");
			for(r=0;r<rl;r++)
			{
				for(c=0;c<cl;c++)
				{
					System.out.print("\t"+a[r][c]);
				}
				System.out.println("\n");
			}

		System.out.println("\n Diagonal Elements:");
			for(r=0;r<rl;r++)
			{
				for(c=0;c<cl;c++)
				{
					if(r==c)
					{
						System.out.print("\t"+a[r][c]);
					}
				}
				System.out.println("\n");
			}


		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}
class labq24
{
	public static void main(String aa[])
	{
		xyz x=new xyz();
	}
}

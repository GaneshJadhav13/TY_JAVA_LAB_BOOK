import java.io.*;
import java.lang.*;

class xyz
{
	int r=0;
	int rl=0;
	int c=0;
	int cl=0;
	int dsum=0;
	int ndsum=0;
	int ch=0;


	public xyz()
	{
		try
		{
			BufferedReader br=new BufferedReader(new InputStreamReader(System.in));

			System.out.println("\n Enter number of rows:");
			rl=Integer.parseInt(br.readLine());

			System.out.println("\n Enter number of cols:");
			cl=Integer.parseInt(br.readLine());


			int a[][] = new int[rl][cl];

			for(r=0;r<rl;r++)
			{
				for (c=0;c<cl;c++)
				{
					System.out.println("Enter Values for "+r+" and "+c);
					a[r][c]=Integer.parseInt(br.readLine());
				}
			}

			// print
			for (r=0;r<rl;r++)
			{
				for(c=0;c<cl;c++)
				{
					System.out.print("\t"+a[r][c]);
				}
				System.out.println("\n");
			}
			System.out.println("\n*-----Operations On 2D Array-------*");
			System.out.println("\n 1. display the sum of diagonal elements..");
			System.out.println("\n 2. display the sum of non-diagonal elements..");
			System.out.println("\n Enter Your coice :");
			ch=Integer.parseInt(br.readLine());

			if(ch==1)
			{
				for (r=0;r<rl;r++)
				{
					for(c=0;c<cl;c++)
					{
						if(r==c)
						{
							dsum=dsum+a[r][c];
						}
					}
				}
				System.out.println("Sum of All diagonal values are= "+dsum);
			}
			else if(ch==2)
			{
				for (r=0;r<rl;r++)
				{
					for(c=0;c<cl;c++)
					{
						if(r!=c)
						{
							ndsum=ndsum+a[r][c];
						}
					}
				}
				System.out.println("Sum of All diagonal values are= "+ndsum);
			}
			else
			{
				System.out.println("Invalid choice !");
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}
class labq9
{
	public static void main(String aa[])
	{
		xyz x=new xyz();
	}
}
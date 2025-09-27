import java.io.*;
import java.lang.*;

class xyz
{
	int r=0;
	int rl=0;
	int c=0;
	int cl=0;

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

			//choice
			System.out.println("\n *------Array Operations------* :");
			System.out.println("\n 1.Display Lower  Triangle :");
			System.out.println("\n 2.Display Upper  Triangle :");

			System.out.println("\n Enter Your choice: ");
			ch=Integer.parseInt(br.readLine());

			if(ch==1)
			{
				for(r=0;r<rl;r++)
				{
					for(c=0;c<cl;c++)
					{
						if(r<c)
						{
							System.out.println("\n Lower triangle elements:"+a[r][c]);
						}
					}
				}
			}
			else if(ch==2)
			{
				for(r=0;r<rl;r++)
				{
					for(c=0;c<cl;c++)
					{
						if(r>c)
						{
							System.out.println("\n Upper triangle elements:"+a[r][c]);
						}
					}
				}
			}
			else
			{
				System.out.println("Choice thik se daal !");
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}
class labq10
{
	public static void main(String aa[])
	{
		xyz x=new xyz();
	}
}
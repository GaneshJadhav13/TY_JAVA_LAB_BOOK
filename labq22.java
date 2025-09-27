import java.io.*;

class xyz
{
	int n;
	int i=0;
	int num=0;
	boolean found=false;
	public xyz()
	{
		try
		{
			BufferedReader br=new BufferedReader(new InputStreamReader(System.in));

			System.out.println("Enter the size of array:");
			n=Integer.parseInt(br.readLine());

			int a[]= new int [n];

			for (i=0;i<n;i++)
			{
				System.out.println("\n Enter values for="+i+" : ");
				a[i]=Integer.parseInt(br.readLine());
			}

			//display

			for (i=0;i<n;i++)
			{
				System.out.println("\n"+a[i]);
			}

			// enter and check

			System.out.println("\n Enter number to check in Array:");
			num=Integer.parseInt(br.readLine());

			for (i=0;i<n;i++)
			{
				if (a[i]==num)
				{
					found=true;
					break;
				}

			}

			if(found)
				{
					System.out.println("Yes Number Is Exist In Array .");

				}else
				{
					System.out.println("Yes Number Is Not Exist In Array .");

				}

		}
		catch(Exception e)
		{
			System.out.println(e);
		}

	}
}
class labq22
{
	public static void main(String a[])
	{
		xyz x=new xyz();
	}
}
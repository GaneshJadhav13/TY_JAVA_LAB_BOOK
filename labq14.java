import java.io.*;

class xyz
{
	int n=0;
	int ch=0;
	int i=0;
	int sum=0;
	int evensum=0;

	public xyz()
	{
		try
		{
			BufferedReader br=new BufferedReader (new InputStreamReader(System.in));

			System.out.println("\n Enter the size of array:");
			n=Integer.parseInt(br.readLine());

			int a[]=new int [n];

			for(i=0;i<n;i++)
			{
				System.out.print("\n Enter value for "+i+" : ");
				a[i]=Integer.parseInt(br.readLine());
			}

			//display

			for(i=0;i<n;i++)
			{
				System.out.println("\n "+a[i]);
			}

			System.out.println("\n 1. Display Sum of all Elements :");
			System.out.println("\n 2. Display Sum all Even Elements :");
			System.out.println("\n Enter Your Choice:");
			ch=Integer.parseInt(br.readLine());

			if(ch==1)
			{
				for(i=0;i<n;i++)
				{
					sum=sum+a[i];
				}
				System.out.print("\n Sum of All Array Values= "+sum+"\n");
			}

			else if(ch==2)
			{
				for(i=0;i<n;i++)
					{
						if(a[i]%2==0)
						{
							evensum=evensum+a[i];
						}
					}
				System.out.print("\n Sum of All Even Values= "+evensum+"\n");
			}
			else
			{
				System.out.println("\n Invalid choice !");
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}
class labq14
{
	public static void main(String aa[])
	{
		xyz x=new xyz();
	}
}
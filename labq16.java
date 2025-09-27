import java.io.*;

class xyz
{

	int n=0;
	int ch=0;
	int i=0;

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
			int max=a[0];
			int min=a[0];


			//display

			for(i=0;i<n;i++)
			{
				System.out.println("\n "+a[i]);
			}

			System.out.println("\n 1. Display Max value from Elements :");
			System.out.println("\n 2. Display Min Value from Elements :");
			System.out.println("\n Enter Your Choice:");
			ch=Integer.parseInt(br.readLine());

			if(ch==1)
			{
				for(i=0;i<n;i++)
				{
					if (a[i]>max)
					{
						max=a[i];
					}
				}
				System.out.print("\n Max value from Array = "+max+"\n");
			}

			else if(ch==2)
			{
				for(i=0;i<n;i++)
					{
						if(a[i]<min)
						{
							min=a[i];
						}
					}
				System.out.print("\n Min Value from array= "+min+"\n");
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
class labq16
{
	public static void main(String aa[])
	{
		xyz x=new xyz();
	}
}
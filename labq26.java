/*

26) Write a java program to accept one dimensional array from user and print that array on the
command prompt and also print all array elements in reverse order.
*/

import java.io.*;

class xyz
{
	int n=0;
	int i=0;

	public xyz()
	{
		try
		{
			BufferedReader br=new BufferedReader (new InputStreamReader(System.in));

			System.out.println("\n Enter array size:");
			n=Integer.parseInt(br.readLine());

			int a[]=new int [n];

			for(i=0;i<n;i++)
			{
				System.out.println("\n Enter value at "+i+" :");
				a[i]=Integer.parseInt(br.readLine());

			}

			//display
			for(i=0;i<n;i++)
			{
				System.out.println("\n"+a[i]);
			}

			System.out.println("\n Reverse Array :");
			for(i=n-1;i>=0;i--)
			{
				System.out.println("\n"+a[i]);
			}

		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}
class labq26
{
	public static void main(String a[])
	{
		xyz z=new xyz();
	}
}
import rectangle.area;

import java.io.*;


public class labq27
{
	public static void main(String aa[])
	{
		int l=0;
		int b=0;
		try
		{
			BufferedReader br=new BufferedReader(new
			InputStreamReader(System.in));

			System.out.print("\n Enter Length:");
			l=Integer.parseInt(br.readLine());

			System.out.print("\n Enter breadth:");
			b=Integer.parseInt(br.readLine());

		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		area p=new area();
		p.accept(l,b);
		p.display();

	}
}

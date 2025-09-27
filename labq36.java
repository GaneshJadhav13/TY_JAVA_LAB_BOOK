/* 36 Write a java program to accept the file name from user and print the count of all the upper case letters, lower case letters and
count of all the digits on the command prompt*/

import java.io.*;

class xyz
{
	FileInputStream fin=null;
	FileOutputStream fout=null;
	int x=0;
	String file1;
	int ucount=0;
	int lcount=0;
	int dcount=0;


	public xyz()
	{
		try
		{
			BufferedReader br=new BufferedReader(new InputStreamReader(System.in));

			System.out.println("\n Enter file name:");
			file1=br.readLine();

			fin=new FileInputStream(file1);

			while((x=fin.read())!=-1)
			{
				if(Character.isUpperCase((char)x))
				{
					ucount=ucount+1;

				}
				else if(Character.isLowerCase((char)x))
				{
					lcount=lcount+1;
				}
				else if(Character.isDigit((char)x))
				{
					dcount=dcount+1;
				}
			}
			x++;

			System.out.println("\n The count of all uppercase ="+ucount);
			System.out.println("\n The count of all lowercase ="+lcount);
			System.out.println("\n The count of all digits ="+dcount);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}
class labq36
{
	public static void main(String a[])
	{
		xyz  x=new xyz();
	}
}

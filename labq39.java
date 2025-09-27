/* 39 Write a java program to accept the file name from user and copy all upper case letters from that file to lower case and all lower
case
letters to upper case letter into another file.*/

import java.io.*;
import java.lang.*;

class file
{
	FileInputStream fin=null;
	FileOutputStream fout=null;
	int x=0;

	String file1, file2;

	public file()
	{
		try
		{
			BufferedReader br=new BufferedReader(new InputStreamReader(System.in));

			System.out.println("\n Enter first file name:");
			file1=br.readLine();

			System.out.println("\n Enter second file name: ");
			file2=br.readLine();

			fin=new FileInputStream(file1);
			fout=new FileOutputStream(file2);

			while((x=fin.read())!=-1)
			{
				if(Character.isUpperCase((char)x))
				{
					fout.write(Character.toLowerCase((char)x));
				}
				else if(Character.isLowerCase((char)x))
				{
					fout.write(Character.toUpperCase((char)x));
				}
				x++;

			}
			System.out.println("\n ALL UpperCase into Lowercase and All lowerCase into Uppercase has Transformed into new File !");
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}

}
class labq39
{
	public static void main(String aa[])
	{
		file f1=new file();
	}
}




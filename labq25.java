/*25) Write a Java program to create a LinkedList of integers, add elements at the beginning and end,
and display the list.*/

import java.io.*;
import java.util.*;

class xyz
{
	public xyz()
	{
		LinkedList l1=new LinkedList();

		l1.add(10);
		l1.add(11);
		l1.add(12);
		l1.add(13);
	System.out.println("Linked List of integers:"+l1);

		l1.addFirst(14);
	System.out.println("After adding at beginning Linked List of integers:"+l1);

		l1.addLast(15);
	System.out.println(" After adding at last Linked List of integers:"+l1);


	}
}
class labq25
{
	public static void main(String aa[])
	{
		xyz z=new xyz();

	}
}
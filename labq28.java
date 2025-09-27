/*28) Write a Java AWT program to create a student registration form using TextField, Checkbox, and
Button.*/

import java.io.*;
import java.awt.*;

class xyz extends Frame
{
		Panel p;

		Label l1,l2,l3,l4,l5;

		TextField t1,t2,t3,t4;
		Checkbox c1,c2,c3,c4;

		Button b1,b2;

		public xyz()
		{
			p =new Panel();


			l1=new Label("Enter name:");
			l2=new Label("Enter Phone:");
			l3=new Label("Enter Address:");
			l4=new Label("Enter Email:");
			l5=new Label("Select Hobbies:");


			t1=new TextField(20);
			t2=new TextField(20);
			t3=new TextField(20);
			t4=new TextField(20);

			c1= new Checkbox("Reading");
			c2= new Checkbox("Playing");
			c3= new Checkbox("Singing");
			c4= new Checkbox("Scrolling");

			b1=new Button("Submit");
			b2=new Button("Cancel");

			add(p);
			p.add(l1);
			p.add(t1);

			p.add(l2);
			p.add(t2);

			p.add(l3);
			p.add(t3);

			p.add(l4);
			p.add(t4);

			p.add(l5);
			p.add(c1);
			p.add(c2);
			p.add(c3);
			p.add(c4);


			p.add(b1);
			p.add(b2);

			setSize(400,400);
			setVisible(true);

		}
}
class labq28
{
	public static void main(String a[])
	{
		xyz x=new xyz();
	}
}

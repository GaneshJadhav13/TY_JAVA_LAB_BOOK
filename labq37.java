/*37 Write a java program to create one frame with menubar, menu (FILE , EIDT) and menu items for FILE(new, copy , paste )  and menu
items for EDIT (
open and close)*/

import java.io.*;
import java.awt.*;

class xyz extends Frame
{
	MenuBar mb;
	Menu f1,e1,v1;

	MenuItem n1,o1,c1, c2,c3,p1,z1,e2;

	public xyz()
	{
		mb=new MenuBar();
		setMenuBar(mb);

		f1=new Menu("FILE");
		e1=new Menu("EDIT");
		v1=new Menu("VIEW");

		mb.add(f1);
		mb.add(e1);
		mb.add(v1);

		n1=new MenuItem("new");
		o1=new MenuItem("open");
		c1=new MenuItem("close");

		f1.add(n1);
		f1.add(o1);
		f1.add(c1);

		c2=new MenuItem("cut");
		c3=new MenuItem("copy");
		p1=new MenuItem("paste");

		e1.add(c2);
		e1.add(c3);
		e1.add(p1);

		z1=new MenuItem("zoom");
		e2=new MenuItem("exit");

		v1.add(z1);
		v1.add(e2);

		setSize(500,500);
		setVisible(true);
	}
}
class labq37
{
	public static void main(String aa[])
	{
		xyz x=new xyz();
	}
}


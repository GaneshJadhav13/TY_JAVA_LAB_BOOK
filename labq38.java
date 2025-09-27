/*

38) Write a Java program which will create a frame if we try to close it, it
should it’s color and it remains visible on the screen(Use swing).

*/

import java.io.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;


class xyz extends Frame implements WindowListener // if we use JFrame , could not execute code
{

	public xyz()
	{
		setSize(400,400);
		setVisible(true);
		addWindowListener(this);
	}
	public void windowActivated(WindowEvent we)
	{

	}
	public void windowDeactivated(WindowEvent we)
	{

	}
	public void windowIconified(WindowEvent we)
	{

	}
	public void windowDeiconified(WindowEvent we)
	{


	}
	public void windowOpened(WindowEvent we)
	{

	}
	public void windowClosed(WindowEvent we)
	{

	}
	public void windowClosing(WindowEvent we)
	{
		setBackground(Color.RED);
	}
}
class labq38
{
	public static void main(String a[])
	{
		xyz x=new xyz();
	}

}
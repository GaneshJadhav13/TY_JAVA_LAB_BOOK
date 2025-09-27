import java.io.*;
import java.awt.*;
import java.awt.event.*;

class xyz extends Frame implements MouseListener ,MouseMotionListener

{
	Panel p;

	TextField t1;
	int x=0;
	int y=0;
	public xyz()
	{	p=new Panel();
		t1=new TextField(20);
		add(p);
		p.add(t1);
		setSize(400,400);
		setVisible(true);

		p.addMouseListener(this);
		p.addMouseMotionListener(this);
	}

	public void mouseEntered(MouseEvent me)
	{
		x=me.getX();
		y=me.getY();
		t1.setText("Mouse Entered at X = "+x+" Y = "+y);
	}
	public void mouseMoved(MouseEvent me)
	{
		x=me.getX();
		y=me.getY();
		t1.setText("Mouse Moved at X="+x+" Y "+y);
	}
	public void mouseExited(MouseEvent me)
	{
		x=me.getX();
		y=me.getY();
		t1.setText("Mouse Exited at X="+x+" Y "+y);
	}
	public void mousePressed(MouseEvent me)
	{
		x=me.getX();
		y=me.getY();
		t1.setText("Mouse Pressed at X="+x+" Y "+y);
	}
	public void mouseReleased(MouseEvent me)
	{
		x=me.getX();
		y=me.getY();
		t1.setText("Mouse Released at X="+x+" Y "+y);
	}
	public void mouseDragged(MouseEvent me)
	{
		x=me.getX();
		y=me.getY();
		t1.setText("Mouse Dragged at X="+x+" Y "+y);
	}
	public void mouseClicked(MouseEvent me)
	{
		x=me.getX();
		y=me.getY();
		t1.setText("Mouse Clicked at X="+x+" Y "+y);
	}

}
class labq17
{
	public static void main(String a[])
	{
		xyz x=new xyz();
	}
}
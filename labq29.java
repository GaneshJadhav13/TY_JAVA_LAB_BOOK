import java.io.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;


class tnine extends JFrame implements ActionListener
{
	JPanel p;
	JLabel l1,l2;
	JTextField t1,t2;
	int n1,n2;
	JButton b1;

	public tnine()
	{
		p =new JPanel();

		l1=new JLabel("Enter num 1:");
		l2=new JLabel("Enter num 2:");

		t1=new JTextField(10);
		t2=new JTextField(10);

		b1=new JButton("Check");

		add(p);

		p.add(l1);
		p.add(t1);

		p.add(l2);
		p.add(t2);

		p.add(b1);

		setSize(200,200);
		setVisible(true);

		b1.addActionListener(this);

	}
	public void actionPerformed(ActionEvent ae)
	{
		Object ob=ae.getSource();

		n1=Integer.parseInt(t1.getText());
		n2=Integer.parseInt(t2.getText());


		if(n1==n2)
		{
			JOptionPane.showMessageDialog(null,"Numbers R same ");
		}
		else
		{
			JOptionPane.showMessageDialog(null,"Numbers R Not same ");

		}
	}
}
class labq29
{
	public static void main(String a[])
	{
		tnine t=new tnine();

	}
}
import java.awt.event.*;
import javax.swing.*;

class loginFailed extends Exception
{

}

class nineteen extends JFrame implements ActionListener
{
	JPanel p;
	JLabel l1,l2;
	JTextField t1;
	JPasswordField t2;
	JButton b1,b2;
	String s1,s2;
	int cnt;
	public nineteen()
	{
			p =new JPanel();

			l1=new JLabel("Enter Username:");
			l2=new JLabel("Enter Password:");

			t1=new JTextField(20);
			t2=new JPasswordField(20);

			b1=new JButton("LOGIN");
			b2=new JButton("CLEAR");

			add(p);

			p.add(l1);
			p.add(t1);

			p.add(l2);
			p.add(t2);

			p.add(b1);
			p.add(b2);

			setSize(400,500);
			setVisible(true);
			b1.addActionListener(this);
			b2.addActionListener(this);


	}
	public void actionPerformed(ActionEvent ae)
	{
		Object ob= ae.getSource();
		try
		{
			if(ob==b1)
			{
				s1=t1.getText();
				s2=t2.getText();

				if(s1.equals(s2))
				{
					JOptionPane.showMessageDialog(null,"Welcome "+s1);
				}
				else
				{
					throw new loginFailed();
				}
			}
			else
			{
				if(ob==b2)
				{
					t1.setText("");
					t2.setText("");
					t1.requestFocus();
				}
			}



		}
		catch(loginFailed f1)
		{
			cnt++;
			JOptionPane.showMessageDialog(null, "Login Failed !");
			t1.setText("");
			t2.setText("");
			t1.requestFocus();
			if(cnt==3)
			{
				JOptionPane.showMessageDialog(null,"All Attempts Over !");
				System.exit(0);
			}
		}
	}
}
class labq19
{
	public static void main(String a[])
	{
		nineteen n=new nineteen();
	}
}
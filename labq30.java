import java.io.*;
import java.awt.event.*;
import java.applet.*;
import java.awt.*;

public class labq30 extends Applet implements ActionListener
{
    Panel p;
    Label l1, l2;
    TextField t1, t2;
    Button b1;

    public void init()
    {
        p = new Panel();

        l1 = new Label("Username:");
        l2 = new Label("Password:");

        t1 = new TextField(20);
        t2 = new TextField(20);
        t2.setEchoChar('*');

        b1 = new Button("Login");
        add(p);

        p.add(l1);
        p.add(t1);
        p.add(l2);
        p.add(t2);
        p.add(b1);

        setSize(400, 400);
    }

    public void start()
    {
        setSize(400, 400);
        b1.addActionListener(this);
    }

    public void actionPerformed(ActionEvent ae)
    {
        Object ob = ae.getSource();
        if (ob == b1)
        {
            if (t1.getText().equals(t2.getText()))
            {
                showStatus("Login Successful");
            }
            else
            {
                showStatus("Login Failed");
            }
        }
    }
}

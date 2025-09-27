/*Write a java program to accept to accept the details
of  an
employee like emp no , emp name and emp salary and
display
all these details on the next frame.*/
import java.io.*;
import java.awt.*;
import java.awt.event.*;

class FirstFrame extends Frame implements ActionListener
{
    Panel p;
    Label l1, l2, l3;
    TextField t1, t2, t3;
    Button b1;

    public FirstFrame()
    {
        p = new Panel();

        l1 = new Label("Enter Employee Number:");
        l2 = new Label("Enter Employee Name:");
        l3 = new Label("Enter Employee Salary:");

        t1 = new TextField(20);
        t2 = new TextField(20);
        t3 = new TextField(20);

        b1 = new Button("Submit");
        b1.addActionListener(this);

        // Add components manually
        p.add(l1);
        p.add(t1);

        p.add(l2);
        p.add(t2);

        p.add(l3);
        p.add(t3);

        p.add(b1);

        add(p);
        setTitle("Employee Input Form");
        setSize(400, 300);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        // Read input from text fields
        String empNo = t1.getText();
        String empName = t2.getText();
        String empSal = t3.getText();

        // Open second frame and pass the data
        new SecondFrame(empNo, empName, empSal);
    }
}

class SecondFrame extends Frame
{
    Panel p;
    Label l1, l2, l3;
    TextField t1, t2, t3;

    public SecondFrame(String empNo, String empName, String empSal)
    {
        p = new Panel();

        l1 = new Label("Employee Number:");
        l2 = new Label("Employee Name:");
        l3 = new Label("Employee Salary:");

        t1 = new TextField(20);
        t2 = new TextField(20);
        t3 = new TextField(20);

        // Set text using setText (your method)
        t1.setText(empNo);
        t2.setText(empName);
        t3.setText(empSal);

        // Add components to panel (your method)
        p.add(l1);
        p.add(t1);

        p.add(l2);
        p.add(t2);

        p.add(l3);
        p.add(t3);

        add(p);
        setTitle("Employee Details");
        setSize(400, 300);
        setVisible(true);
    }
}

class labq40
{
    public static void main(String args[])
    {
        new FirstFrame();
    }
}

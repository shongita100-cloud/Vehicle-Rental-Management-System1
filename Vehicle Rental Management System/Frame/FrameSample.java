package Frame;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import Entity.Entity;
import java.io.*;

public class FrameSample extends JFrame implements ActionListener {

    // Step 1: Variable Declaration

    private Font f1, f2, f3;
    private Color c1, c2;

    private JPanel panel1;

    private JLabel label1, label2,label3, label4, label5,
         	label6, label7, label8, label9, label10, label11,
            label12, label13, label14, label15;
			
	private DefaultTableModel model;		

    private JTextField tf1, tf2, tf3, tf4;

    private JPasswordField pf1;

    private JButton bt1, bt2, bt3;

    private JRadioButton rb1, rb2;

    private ButtonGroup bg1;

    private JCheckBox cb1, cb2, cb3;

    private JComboBox jb;

    private JTextArea ta1;

    private ImageIcon img;

    private JTable table;
	private File file;
	private FileReader fr;


    // Step 2: Constructor

    public FrameSample() {

        // Step 2(a): Frame

        super("Vehicle Rental Management System");

        super.setSize(960, 540);
		
        super.setLocationRelativeTo(null);
        super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        // Step 2(b): Panel

        panel1 = new JPanel();
        panel1.setLayout(null);

        panel1.setPreferredSize(new Dimension(790, 1450));

        c2 = new Color(210, 245, 238);
        panel1.setBackground(c2);


        // Step 2(c): Font and Color

        f1 = new Font("Arial", Font.BOLD, 20);
        f2 = new Font("Arial", Font.PLAIN, 13);
        f3 = new Font("Arial", Font.BOLD, 15);

        c1 = new Color(0, 105, 90);


        // Step 3: Project Heading

        label1 = new JLabel("VEHICLE RENTAL MANAGEMENT SYSTEM");
        label1.setBounds(230, 10, 650, 25);
        label1.setFont(f1);
        label1.setForeground(c1);
        panel1.add(label1);

        // Step 4: Vehicle Image
		ImageIcon rawImg = new ImageIcon("Picture/Car.jpeg");
        Image scaledImg = rawImg.getImage().getScaledInstance(95, 55, Image.SCALE_SMOOTH);
        img = new ImageIcon(scaledImg);
		label2 = new JLabel(img);
		label2.setBounds(25 ,42 ,95 ,55);
		panel1.add(label2);

        label3 = new JLabel("Vehicle Rental Service");
        label3.setBounds(135, 46, 250, 20);
        label3.setFont(f3);
        label3.setForeground(Color.BLACK);
        panel1.add(label3);


        label4 = new JLabel("Customer & Vehicle Information");
        label4.setBounds(135, 68, 280, 20);
        label4.setFont(f2);
        label4.setForeground(c1);
        panel1.add(label4);


        // Step 5: Rental Information

        label5 = new JLabel("Rental Information");
        label5.setBounds(25, 112, 200, 20);
        label5.setFont(f3);
        label5.setForeground(c1);
        panel1.add(label5);


        // Customer Name

        label6 = new JLabel("Customer Name");
        label6.setBounds(25, 142, 130, 26);
        label6.setFont(f2);
        panel1.add(label6);

        tf1 = new JTextField();
        tf1.setBounds(160, 142, 270, 26);
        tf1.setFont(f2);
        panel1.add(tf1);


        // Phone Number

        label7 = new JLabel("Phone Number");
        label7.setBounds(25, 180, 130, 26);
        label7.setFont(f2);
        panel1.add(label7);

        tf2 = new JTextField();
        tf2.setBounds(160, 180, 270, 26);
        tf2.setFont(f2);
        panel1.add(tf2);


        // Customer Password

        label8 = new JLabel("Customer Password");
        label8.setBounds(25, 218, 130, 26);
        label8.setFont(f2);
        panel1.add(label8);

        pf1 = new JPasswordField();
        pf1.setBounds(160, 218, 270, 26);
        pf1.setFont(f2);
        panel1.add(pf1);


        // Vehicle Name

        label9 = new JLabel("Vehicle Name");
        label9.setBounds(25, 256, 130, 26);
        label9.setFont(f2);
        panel1.add(label9);

        tf3 = new JTextField();
        tf3.setBounds(160, 256, 270, 26);
        tf3.setFont(f2);
        panel1.add(tf3);


        // Vehicle Number

        label10 = new JLabel("Vehicle Number");
        label10.setBounds(25, 294, 130, 26);
        label10.setFont(f2);
        panel1.add(label10);

        tf4 = new JTextField();
        tf4.setBounds(160, 294, 270, 26);
        tf4.setFont(f2);
        panel1.add(tf4);


        // Vehicle Type

        label11 = new JLabel("Vehicle Type");
        label11.setBounds(25, 332, 130, 26);
        label11.setFont(f2);
        panel1.add(label11);

        String items[] = new String[]
		{
            " ",
            "Car",
            "SUV",
            "Bike",
            "Microbus",
            "Pickup"
        };

        jb = new JComboBox(items);
        jb.setBounds(160, 332, 270, 26);
        jb.setFont(f2);
        panel1.add(jb);
		// Additional Information
		label12 = new JLabel("Additional Info:");
        label12.setBounds(25, 370, 130, 26);
        label12.setFont(f2);
        panel1.add(label12);
		
		ta1 = new JTextArea();
        ta1.setBounds(160, 370, 270, 65);
        ta1.setFont(f2);
        ta1.setLineWrap(true);
        ta1.setWrapStyleWord(true);
        panel1.add(ta1);


        // Rental Duration

        label13 = new JLabel("Rental Duration");
        label13.setBounds(465, 142, 125, 26);
        label13.setFont(f2);
        panel1.add(label13);

        rb1 = new JRadioButton("1 day");
        rb1.setBounds(595, 142, 85, 26);
        rb1.setFont(f2);
        rb1.setBackground(c2);
        panel1.add(rb1);

        rb2 = new JRadioButton("1 week");
        rb2.setBounds(690, 142, 85, 26);
        rb2.setFont(f2);
        rb2.setBackground(c2);
        panel1.add(rb2);

        bg1 = new ButtonGroup();
        bg1.add(rb1);
        bg1.add(rb2);


        // Additional Services

        label14 = new JLabel("Additional Services");
        label14.setBounds(465, 180, 130, 26);
        label14.setFont(f2);
        panel1.add(label14);

        cb1 = new JCheckBox("AC");
        cb1.setBounds(595, 180, 50, 26);
        cb1.setFont(f2);
        cb1.setBackground(c2);
        panel1.add(cb1);

        cb2 = new JCheckBox("Driver");
        cb2.setBounds(650, 180, 70, 26);
        cb2.setFont(f2);
        cb2.setBackground(c2);
        panel1.add(cb2);

        cb3 = new JCheckBox("GPS");
        cb3.setBounds(725, 180, 60, 26);
        cb3.setFont(f2);
        cb3.setBackground(c2);
        panel1.add(cb3);
        
		// Buttons

        bt1 = new JButton("Submit");
        bt1.setBounds(465, 228, 95, 32);
        bt1.setFont(f3);
        bt1.setBackground(Color.GREEN);
        panel1.add(bt1);
		bt1.addActionListener(this);

        bt2 = new JButton("Clear");
        bt2.setBounds(580, 228, 90, 32);
        bt2.setFont(f3);
        bt2.setBackground(Color.GREEN);
        panel1.add(bt2);
		bt2.addActionListener(this);

        bt3 = new JButton("Exit");
        bt3.setBounds(690, 228, 95, 32);
        bt3.setFont(f3);
        bt3.setBackground(Color.GREEN);
        panel1.add(bt3);
		bt3.addActionListener(this);


        // JTable

        label15 = new JLabel("Vehicle Rental Records");
        label15.setBounds(465, 278, 250, 22);
        label15.setFont(f3);
        label15.setForeground(c1);
        panel1.add(label15);

        String column[] = {
            "Customer",
            "Vehicle",
            "V.Number",
            "Type",
            "Duration"
        };

        model = new DefaultTableModel(column, 0);

        table = new JTable(model);
        table.setFont(f2);
        table.setRowHeight(22);
		
	    // Step 6: Scroll Pane

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBounds(465, 305, 460, 130);
        panel1.add(tableScroll);

        super.add(panel1);

        super.setVisible(true);

    }
	
	
	public void actionPerformed(ActionEvent ae)
	{
		
		if(ae.getSource()==bt3){
			System.exit(0);
		}
		if(ae.getSource()==bt2){
			clearForm();
			
		}
		if(ae.getSource()==bt1){
			try{
		     String name =tf1.getText();	
			 String phone =tf2.getText();
			 String password=pf1.getText();
			 String vehicle =tf3.getText();
			 String number =tf4.getText();
			 String Duration;
			
			 String type=jb.getSelectedItem().toString();
			
			 if(rb1.isSelected()){
				Duration="1 day";
			 }
			 else if(rb2.isSelected()){
				Duration="1 week";
			 }
			 else Duration="";
			 if(name.isEmpty()||phone.isEmpty()||password.isEmpty()||vehicle.isEmpty()||number.isEmpty()||jb.getSelectedIndex()==0||(!rb1.isSelected()&&!rb2.isSelected())){
				throw new Exception("FILL EVERYTHING UP!");
			}
			if(!phone.matches("01[3-9][0-9]{8}")){
				throw new Exception("ENTER VALID NUMBER");
			}
			Entity en=new Entity(name,phone,password,vehicle,number,type,Duration);
			en.insertInfo();
			
			model.addRow(new Object[]{name,vehicle,number,type,Duration});
			
			check();
			clearForm();
			JOptionPane.showMessageDialog(this," SUBMITION SUCCESSFUL ");
			}
			catch(Exception e){
				JOptionPane.showMessageDialog(this,e.getMessage(),"Input Error",JOptionPane.ERROR_MESSAGE);
				
			}
			
		}
		
		
		
	}
	private void clearForm()
	{
	    tf1.setText("");
	    tf2.setText("");
		pf1.setText("");
		tf3.setText("");
		tf4.setText("");
		ta1.setText("");
			
		jb.setSelectedIndex(0);
			
		bg1.clearSelection();
			
		cb1.setSelected(false);
		cb2.setSelected(false);
		cb3.setSelected(false);	
	}
	
	private void check()
	{
		try
		{
			file = new File("Data/userdata.txt");
			if(file.exists())
			{
				//show in the frame
				fr = new FileReader(file);
				BufferedReader br = new BufferedReader(fr);
				
				String line;
				while((line = br.readLine()) != null)
				{
					ta1.append(line+ "\n");
				}
				
				br.close();
			}
		}
		catch(IOException io)
		{
			JOptionPane.showMessageDialog(this,"Error");
		}
	}
	
	
	
	
	
	
	
	
	
	
}
package Entity;

import javax.swing.*;
import java.io.*;

public class Entity
{
	
	private String name;
    private String phone;
    private String password;
    private String vehicle;
    private String number;
    private String type;
    private String Duration;
	private File file;
	private FileWriter fw;
	
	public Entity()
	{
		
	}
	public Entity(String name,String phone,String password,String vehicle,String number,String type,String Duration)
	{
		this.name = name;
        this.phone = phone;
        this.password = password;
        this.vehicle = vehicle;
        this.number = number;
        this.type = type;
        this.Duration = Duration;
	}
	
	public void insertInfo()
	{
		try
		{
			file= new File("Data/userdata.text");
			if(!file.exists())
			{
				file.createNewFile();	
			}
			
			fw = new FileWriter(file, true);			
			fw.write("------------Information:------------\n");
			fw.write("Name: "+name+"\n");
			fw.write("Password: "+password+"\n");
			fw.write("Phone Number: "+phone+"\n");
			fw.write("Vehicle Name: "+vehicle+"\n");
			fw.write("Vehicle Number: "+number+"\n");
			fw.write("Type: "+type+"\n");
			fw.write("Duration: "+Duration+"\n");
			fw.flush(); //to save the text file after writing
			fw.close(); //to close the text file
	    }
		 catch(IOException io)
		 {
			JOptionPane.showMessageDialog(null,"Error");
		 }
			
	}
 }
	
	
	

package com.SwagLab.Utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class PropertiesUTL {
	
	
	public Properties prop;
	
	public PropertiesUTL ()
	{
		//declare the object of properties file
		prop=new Properties();
		//path of file
		  File f1=new File(System.getProperty("user.dir")+"//Config.data//data.properties");
		  
		  //read in stream
		  FileInputStream fs;
		try {
			fs = new FileInputStream(f1);
			try {

				  //load the file
				prop.load(fs);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		  
		  
		  
		 
		  
		  
		  
	}
	
	public String getData(String key)
	{
		return prop.getProperty(key);
	}

}

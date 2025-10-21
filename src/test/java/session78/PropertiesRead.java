package session78;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesRead {

	public static void main(String[] args) throws IOException
	{
		FileInputStream fis =new FileInputStream("Properties\\config.properties");
		
		Properties configProp =new Properties();
		
		
		configProp.load(fis);
		
		configProp.getProperty("browser");
		
		
		System.out.println(configProp.getProperty("browser"));
		
	}
	
}

	
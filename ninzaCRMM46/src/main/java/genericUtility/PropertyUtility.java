package genericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.hpsf.Property;

public class PropertyUtility {

	public String toReadDataFromPropertyFile(String key) throws IOException
	{
		FileInputStream fis=new FileInputStream("./src\\test\\resources\\commondata.properties");
		Properties prop=new Properties();
		prop.load(fis);
		String value=prop.getProperty(key);
		return value;
	}
}

package framework.utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesUtilities {

	public static Properties readData(String filename) {
		Properties properties = new Properties();
		try {
			FileInputStream fileinputstream = new FileInputStream(
					System.getProperty("user.dir") + "\\config\\" + filename);
			properties.load(fileinputstream);
		} catch (Exception exp) {
			exp.printStackTrace();
		}
		return properties;
	}

}

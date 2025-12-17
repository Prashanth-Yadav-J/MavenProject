package framework.tests;

import java.io.IOException;
import java.util.Properties;

import framework.utilities.PropertiesUtilities;

public class ReadingDataFromConfigPropertiesFiles {

	public static void main(String[] args) throws IOException {
		Properties properties=PropertiesUtilities.readData("config.properties");
        System.out.println(properties.get("URL"));
        System.out.println(properties.get("EmailorPhone"));
        System.out.println(properties.get("Password"));
	}

}

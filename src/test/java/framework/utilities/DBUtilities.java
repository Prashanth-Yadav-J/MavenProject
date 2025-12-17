package framework.utilities;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

public class DBUtilities  {
	static Properties properties = PropertiesUtilities.readData("config.properties");
	
	public static ResultSet executeQuery(String query) throws SQLException {
		ResultSet dataset=null;
		String username= properties.getProperty("dbUsername");
		String password= properties.getProperty("dbPassword");
		String url= properties.getProperty("dbURL");
		Connection connection=DriverManager.getConnection(url,username,password);
		dataset = connection.createStatement().executeQuery(query);
		return dataset;
	}
	
	
	

	public static void main(String[] args) throws SQLException {
		List<Map<String, String>> data = new ArrayList<>();
				ResultSet rs=DBUtilities.executeQuery("select * from film;");
				while(rs.next()) { //if there is data present in the ResultSet, go to next row
					
					//create a empty map for each row.
					Map<String, String> rowData =  new HashMap<String, String>();
								
					//Convert the resultset into map.
					for(int c=1;c<=rs.getMetaData().getColumnCount(); c++) {
						String columnName = rs.getMetaData().getColumnName(c);
						String columnValue = rs.getString(c);
						rowData.put(columnName, columnValue);				
					}
					
					//add each row data into list
					data.add(rowData);						
						
				}	
System.out.println(data);
System.out.println(data.get(0).get("description"));
	}
}


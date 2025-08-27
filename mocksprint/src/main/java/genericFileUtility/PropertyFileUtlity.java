package genericFileUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyFileUtlity {
	public String readDataFromPropertyFile(String key) throws IOException {
		FileInputStream fis = new FileInputStream("./src/test/resources/demoBlaze.properties");
		Properties pro = new Properties();
		pro.load(fis);
		 String data = pro.getProperty(key);
		return data;
				

	}

}

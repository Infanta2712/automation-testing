package generic_utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.Key;
import java.util.Properties;

public class file_utility {
	FileInputStream fis =null;	
	try {
		fis=new FileInputStream(".src/main/resources/commonData.properties");
	}
	catch(FileNotFoundException e) {
		e.printStackTrace();
	}
	Properties prop=new Properties();
	try {
		prop.load(fis);
	}
	catch(IOException  e) {
		e.printStackTrace();
	}
		return value;
		
	

		}

}
 
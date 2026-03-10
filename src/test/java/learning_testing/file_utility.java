package learning_testing;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class file_utility {

	public static String getDataFromExcel(String sheetName,int rowNum,int cellNum) {
		FileInputStream fis=null;
		Workbook book=null;
		try {
			fis=new FileInputStream(".src/test/resources/testScriptData.xlsx");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			book=WorkbookFactory.create(fis);
		} catch (EncryptedDocumentException | IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Sheet sheet=book.getSheet(sheetName);
		Row row=sheet.getRow
		
		

	}

}

package learning_testing;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;

public class fetching_multiple_data_from__excel {

	@DataProvider
	public String[][]registerData()throws Exception{
		FileInputStream fis=new FileInputStream("./src/test/resources/testScriptData.xlsx");
		Workbook book=WorkbookFactory.create(fis);
		Sheet sheet=book.getSheet("DWS_Register_Data");
		int rowNum=sheet.getPhysicalNumberOfRows();
		int cellNum=sheet.getRow(0).getPhysicalNumberOfCells();
		String[][] data=new String[rowNum-1][cellNum];
		for(int i=1;i<rowNum;i++) {
			for(int j=0;j<cellNum;j++) {
				data[i-1][j]=sheet.getRow(i).getCell(j).toString();
			}
		}
		return data;

	}

}

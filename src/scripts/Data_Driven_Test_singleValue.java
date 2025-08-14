package scripts;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Data_Driven_Test_singleValue {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
	FileInputStream file1 = new FileInputStream("./excel/test_data.xlsx");
	Workbook book = WorkbookFactory.create(file1);
	Sheet sheet1 = book.getSheet("Sheet1");
	Row row1 = sheet1.getRow(4);
	Cell cel = row1.getCell(2);
	//double value = cel.getNumericCellValue();
	//System.out.println("the value:"+value);
	String stVal = cel.getStringCellValue();
	System.out.println("the value:"+stVal);
	//String anyVal = cel.toString();
	//System.out.println("the value:"+value);
	
	}

}

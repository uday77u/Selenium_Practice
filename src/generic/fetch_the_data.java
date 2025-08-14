package generic;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class fetch_the_data {

		public static String get_data(String sheet,int r,int cel) {
			Workbook book = null;
			try
			{
				FileInputStream file1 = new FileInputStream("./excel/test_data.xlsx");
			    book= WorkbookFactory.create(file1);
			}
			
			catch(Exception e)
			{
				e.printStackTrace();
			}
			Sheet sheet1 = book.getSheet(sheet);
			Row row1= sheet1.getRow(r);
			Cell cel1 = row1.getCell(cel);	
			String value = cel1.toString();
			System.out.println("the value:"+value);
			return value;
			}
		
			}
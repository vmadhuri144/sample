package practicedatadriventesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExcelFile {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		//get the excel path location and java object of the physical file
		FileInputStream fis=new FileInputStream("C:\\Users\\LENOVO\\OneDrive\\Desktop\\data\\testdata.xlsx");
				
		//open workbook in read mode
		Workbook wb=WorkbookFactory.create(fis);
		//get the control of sheet
		Sheet sht=wb.getSheet("org");
		//get the control of first row
		Row row=sht.getRow(1);
		//get the control of second cell and read the string data
		Cell cel=row.getCell(2);
		 String data = cel.getStringCellValue();
		//int data=cel.getNumericCellValue();
		System.out.println(data);
		//access row and cell form sheet
		//String value=sht.getRow(0).getCell(0).toString();
		//String value2=sht.getRow(0).getCell(1).toString();
		//print the data
//		System.out.println(value);
//		System.out.println(value2);
//		System.out.println(sht.getLastRowNum());
//		System.out.println(sht.getRow(1).getLastCellNum());
		//close the workbook
		wb.close();
		
		
		
		
		}
}

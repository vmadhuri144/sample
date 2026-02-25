package practicedatadriventesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadMultiplueDataFromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		//get excel path location and create java physical file 
		FileInputStream fis=new FileInputStream("C:\\Users\\LENOVO\\OneDrive\\Desktop\\data\\testdata.xlsx");
		//create a workbook
		Workbook wk=WorkbookFactory.create(fis);
		//get the sheet
		Sheet sht=wk.getSheet("org");
		//access row and cell form sheet
		//String value=sht.getRow(0).getCell(0).toString();
		//String value2=sht.getRow(0).getCell(1).toString();
		//print the data
//		System.out.println(value);
//		System.out.println(value2);
//		System.out.println(sht.getLastRowNum());
//		System.out.println(sht.getRow(1).getLastCellNum());
		int rowcount=sht.getLastRowNum();
		Row r=sht.getRow(0);
		//read multipule data from excel
		for(int i=0;i<=rowcount;i++) {
//		System.out.print(sht.getRow(i).getCell(0).toString());
//		System.out.print(" ");
//		System.out.println(sht.getRow(i).getCell(1).toString());
//		
//		
		
		String col1data=r.getCell(0).toString();
		String col2data=r.getCell(1).toString();
		System.out.println(col1data +"\t"+ col2data);
		}
		//close the workbook
		wk.close();
	}
}

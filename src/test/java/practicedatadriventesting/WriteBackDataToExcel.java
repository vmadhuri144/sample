package practicedatadriventesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WriteBackDataToExcel {

	public static void main(String[] args) throws  IOException {
		FileInputStream fis=new FileInputStream("C:\\Users\\LENOVO\\OneDrive\\Desktop\\data\\testdata.xlsx");
				Workbook w=WorkbookFactory.create(fis);
		Sheet s=w.getSheet("org");
		Row r=s.getRow(1);
		Cell c=r.createCell(4);
		c.setCellType(CellType.STRING);
		c.setCellValue("pass");
		FileOutputStream fos=new FileOutputStream("C:\\Users\\LENOVO\\OneDrive\\Desktop\\data\\testdata.xlsx");
		w.write(fos);
		w.close();
		System.out.println("done");
		
		
		
		
	}

}

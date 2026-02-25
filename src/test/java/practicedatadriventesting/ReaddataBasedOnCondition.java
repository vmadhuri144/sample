package practicedatadriventesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReaddataBasedOnCondition {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		String expectedtestid="TC_02";
		String data1="";
		String data2="";
		String data3="";
		boolean flag=false;
		//get excel path location and create java physical file 
				FileInputStream fis=new FileInputStream("C:\\Users\\LENOVO\\OneDrive\\Desktop\\data\\testdata.xlsx");
				//create a workbook
				Workbook wk=WorkbookFactory.create(fis);
				//get the sheet
				Sheet sht=wk.getSheet("org");
				//access row and cell form sheet
				int rowcount=sht.getLastRowNum();
				for(int i=0;i<=rowcount;i++) {
					String data=" ";
					try {
						data=sht.getRow(i).getCell(0).toString();	
						 if(data.equals(expectedtestid)) {
							 flag=true;
							 data1=sht.getRow(i).getCell(1).toString();
							 data2=sht.getRow(i).getCell(2).toString();
							 data3=sht.getRow(i).getCell(3).toString();
						 }
						 
					}catch(Exception e){}
						
					
				}
				if(flag==true) {
					System.out.println("data is available");
					System.out.println(data1);
					System.out.println(data2);
					System.out.println(data3);
				}
				else
				{
					System.out.println(expectedtestid +"is not available");
				}
					
					
				
				wk.close();
	}	
	}



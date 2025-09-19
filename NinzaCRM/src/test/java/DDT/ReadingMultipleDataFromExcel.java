package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadingMultipleDataFromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("./src\\test\\resources\\ProductDetails.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("product");
		int rowcount=sh.getLastRowNum();
		for(int i=1; i<=rowcount;i++) {
			String Productcategory = sh.getRow(i).getCell(0).getStringCellValue();
			String Productname = sh.getRow(i).getCell(1).getStringCellValue();
			System.out.println(Productcategory+"=="+Productname);
			
		}
		
		

		
	

	}

}

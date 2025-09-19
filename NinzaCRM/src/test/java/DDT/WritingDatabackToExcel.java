package DDT;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WritingDatabackToExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		//FileInputStream fis = new FileInputStream("//C:\\Users\\shwet\\Desktop\\ProductDetails.xlsx"); both the path are correct
		FileInputStream fis = new FileInputStream("/C:\\Users\\shwet\\Desktop\\ProductDetails.xlsx");
		
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("product");
		Row row = sh.getRow(2);
		Cell cell = row.createCell(2);
		cell.setCellType(CellType.STRING);
		cell.setCellValue("Fail");
		FileOutputStream fos=new FileOutputStream("/C:\\Users\\shwet\\Desktop\\ProductDetails.xlsx");
		wb.write(fos);
		wb.close();
		
		
		
		

	}

}

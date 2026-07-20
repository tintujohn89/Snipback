package Utils;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {
static String filePath = "C:\\Automation\\JavaProgramss\\Snipback\\src\\main\\resources\\LoginData.xlsx";
//static String filePath01 = "C:\\Automation\\JavaProgramss\\Snipback\\src\\main\\resources\\ForgotPage.xlsx";
//C:\Automation\JavaProgramss\Snipback\src\main\resources
	//Excel data reading
	public static String getCellData(int row, int col) throws IOException {
		FileInputStream fis = new FileInputStream(filePath);
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		XSSFSheet sheet = wb.getSheet("LoginPage"); //Sheet object created
		if(sheet==null) {
			throw new RuntimeException("Sheet not found");
		}
		if(sheet.getRow(row)==null) {
			throw new RuntimeException("Row not found");
		}
		
		
		XSSFSheet sheet01 = wb.getSheet("ForgotPage");
		if(sheet01==null) {
			throw new RuntimeException("Sheet not found");
		}
		if(sheet01.getRow(row)==null) {
			throw new RuntimeException("Row not found");
		}
		String data = sheet.getRow(row).getCell(col).getStringCellValue();
		
		wb.close();
		
		
		return data;
		
	}
	//data write into excel sheet
	public static void setCellData(int row, int col, String value) throws Exception {
	    
        FileInputStream fis = new FileInputStream(filePath);
        XSSFWorkbook wb = new XSSFWorkbook(fis);
        XSSFSheet sheet = wb.getSheet("LoginPage");

        sheet.getRow(row).createCell(col).setCellValue(value);
   
        FileOutputStream fos = new FileOutputStream(filePath);
        
        wb.write(fos);

        wb.close();
       
        fos.close();
     
}
	

}



package team13.fft.datastore;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import team13.fft.model.Transaction;

public class TransactionReader implements DataReader<Transaction>{
	public static ArrayList<Transaction> load(String fileName) {
		FileInputStream inputStream = null;
		XSSFWorkbook workBook = null;
		ArrayList<Transaction> list = null;
		
		try {
			inputStream = new FileInputStream(fileName);
			workBook = new XSSFWorkbook(inputStream);
			XSSFSheet sheet = workBook.getSheetAt(0);
			
			Iterator<Row> rowIterator = sheet.iterator();
			
			String[] data = new String[5];
			int i = 0;
			
			while(rowIterator.hasNext()) {
				XSSFRow row = (XSSFRow) rowIterator.next();
				
				String date = row.getCell(0).getStringCellValue();
				String desc = row.getCell(1).getStringCellValue();
				double debit = row.getCell(2).getNumericCellValue();
				double credit = row.getCell(3).getNumericCellValue();
				
				/*while(celIterator.hasNext()) {
					XSSFCell cell = (XSSFCell) celIterator.next();
					String value = "";
					
					switch(cell.getCellType()) {
						case STRING: 
							value += cell.getStringCellValue(); 
							break;
						case NUMERIC: 
							value += cell.getNumericCellValue(); 
							break;
						case FORMULA: 
							value += cell.getNumericCellValue(); 
							break;
					}
					
					if (i<5) {
						data[i] = value;
						i++;
					}
				}*/
			}
			
			
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		return list;
		
	}

	@Override
	public ArrayList<Transaction> load() {
		// TODO Auto-generated method stub
		return null;
	}
}

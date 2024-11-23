package team13.fft.datastore;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

import team13.fft.model.StoredTransaction;
import team13.fft.model.Transaction;
import team13.fft.model.TransactionList;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

//Author: Sam Kyataka
public class TransactionWriter implements DataWriter {
	private String fileName;
	private TransactionList list;
	
	public TransactionWriter (String fileIn, TransactionList listIn) {
		fileName = fileIn;
		list = listIn;
	}
	
	@Override
	public boolean upload() {
		boolean success = false;
		if (list != null) {
			FileOutputStream outStream = null;
			FileInputStream inStream = null;
			XSSFWorkbook workBook = null;
			try {
				String sheetName = String.format("%d-%d", list.getYear(), list.getMonth());
				inStream = new FileInputStream(fileName);
				workBook = new XSSFWorkbook(inStream);
				XSSFSheet sheet = workBook.createSheet(sheetName);
				ArrayList<Transaction> data = list.getList();
				
				XSSFRow row = sheet.createRow(0);
				XSSFCell cell1 = row.createCell(0);
				XSSFCell cell2 = row.createCell(1);
				XSSFCell cell3 = row.createCell(2);
				XSSFCell cell4 = row.createCell(3);
				XSSFCell cell5 = row.createCell(4);
				cell1.setCellValue("Date");
				cell2.setCellValue("Description");
				cell3.setCellValue("Amount");
				cell4.setCellValue("Buyer");
				cell5.setCellValue("Category");
				
				for (int i = 1; i < data.size(); i++) {
					row = sheet.createRow(i);
					cell1 = row.createCell(0);
					cell2 = row.createCell(1);
					cell3 = row.createCell(2);
					cell4 = row.createCell(3);
					cell5 = row.createCell(4);
					
					Transaction transaction = data.get(i);
					String date = transaction.getDateString();
					String desc = transaction.getDescription();
					double value = transaction.getValue();
					String buyer = "";
					String category = "";
					
					if (transaction instanceof StoredTransaction) {
						buyer = ((StoredTransaction)transaction).getBuyer();
						category = ((StoredTransaction)transaction).getCategory();
					}
					
					cell1.setCellValue(date);
					cell2.setCellValue(desc);
					cell3.setCellValue(value);
					cell4.setCellValue(buyer);
					cell5.setCellValue(category);
				}
				
				outStream = new FileOutputStream(fileName);
				workBook.write(outStream);
				success = true;
			} catch (IOException e) {
				System.out.println("Writing transactions to given file failed.");
			}
			finally {
				if (inStream != null && outStream != null) {
					try {
						inStream.close();
						workBook.close();
						outStream.close();
					} catch (IOException e) {
						System.out.println("Closing the transaction output streams failed.");
					}
				}
			}
		}
		return success;
	}	
}

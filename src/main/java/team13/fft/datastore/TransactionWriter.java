package team13.fft.datastore;

import java.io.File;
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
			String sheetName = String.format("%d-%d", list.getYear(), list.getMonth());
			
			File file = new File(fileName);
			try (FileInputStream in = (file.exists())? new FileInputStream(file): null;
				 XSSFWorkbook workBook = (file.exists())? new XSSFWorkbook(in):new XSSFWorkbook();){
				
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
				
				for (int i = 1, j = 0; j < data.size(); i++, j++) {
					row = sheet.createRow(i);
					cell1 = row.createCell(0);
					cell2 = row.createCell(1);
					cell3 = row.createCell(2);
					cell4 = row.createCell(3);
					cell5 = row.createCell(4);
					
					Transaction transaction = data.get(j);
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
				FileOutputStream outStream = new FileOutputStream(fileName);
				workBook.write(outStream);
				outStream.close();
				success = true;
			} catch (IOException e) {
				System.out.println("Writing transactions to given file failed.");
				e.printStackTrace();
			}
		}
		return success;
	}	
}

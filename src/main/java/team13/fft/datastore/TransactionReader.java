package team13.fft.datastore;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import team13.fft.model.Transaction;

//Author: Sam Kyataka
public class TransactionReader implements DataReader<Transaction>{
	private String fileName;
	private ArrayList<Transaction> list;
	
	public TransactionReader(String fileIn){
		fileName = fileIn;
	}
	
	@Override
	public ArrayList<Transaction> load() {
		FileInputStream inputStream = null;
		XSSFWorkbook workBook = null;
		list = new ArrayList<Transaction>();
		
		try {
			inputStream = new FileInputStream(fileName);
			workBook = new XSSFWorkbook(inputStream);
			XSSFSheet sheet = workBook.getSheetAt(0);
			
			Iterator<Row> rowIterator = sheet.iterator();
			rowIterator.next();
			while(rowIterator.hasNext()) {
				
				XSSFRow row = (XSSFRow) rowIterator.next();
				
				String date = row.getCell(0).getStringCellValue();
				String desc = row.getCell(1).getStringCellValue();
				double debit = row.getCell(2).getNumericCellValue();
				double credit = row.getCell(3).getNumericCellValue();
				
				int day = 0, month = 0, year = 0;
				Scanner scan = new Scanner(date);
				scan.useDelimiter("-");
				
				while(scan.hasNext()) {
					day = scan.nextInt();
					month = scan.nextInt();
					year = scan.nextInt();
				}
				scan.close();
				
				LocalDate formattedDate = null;
				if(day != 0 && month != 0 & year != 0) {
					formattedDate = LocalDate.of(year, month, day);
				}
				
				double amount = debit;
				boolean isCredit = false;
				
				if (credit != 0) {
					amount = credit;
					isCredit = true;
				}

				if (formattedDate != null) {
					list.add(new Transaction(formattedDate, desc, amount, isCredit));
				}
			}
			
		} catch (IOException | NumberFormatException | IllegalStateException e) {
			System.out.println("Failed reading transactions from file\n");
			e.printStackTrace();
		}
		finally {
			if (inputStream != null) {
				try {
					if(workBook != null) {
						workBook.close();
					}
					inputStream.close();
				} catch (IOException e) {
					System.out.println("Failed in closing input streams\n");
					e.printStackTrace();
				}
			}
		}
		
		return list;
		
	}
}

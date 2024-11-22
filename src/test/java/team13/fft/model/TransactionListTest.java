package team13.fft.model;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import team13.fft.datastore.DataReader;
import team13.fft.datastore.TransactionReader;

public class TransactionListTest {
	@Test
	void testConstructor() {
		String file = "./src/main/java/team13/fft/resources/BankStatementSample.xlsx";
		DataReader<Transaction> reader = new TransactionReader(file);
		TransactionList list = new TransactionList(reader);
		 String correct = "10/22/2019 | LOBLAWS #1066 | 62.78 | Debit\n"
						+ "10/23/2019 | PAYMENT - THANK YOU | 1000.0 | Credit\n"
						+ "10/24/2019 | SOBEYS 849 QPS | 42.69 | Debit\n"
						+ "10/25/2019 | THE ORIGINAL MOM'S RESTAU | 78.11 | Debit\n"
						+ "10/26/2019 | METRO #704 | 46.77 | Debit\n"
						+ "10/27/2019 | PAYMENT - THANK YOU | 1154.34 | Credit\n"
						+ "10/28/2019 | RINGO'S BAR & GRILL | 17.93 | Debit\n"
						+ "10/29/2019 | BELL ALIANT PAP #154 | 225.95 | Debit\n"
						+ "10/30/2019 | NUTRILAWN | 62.68 | Debit\n"
						+ "10/31/2019 | PERKINS FAMILY RESTAUR | 34.92 | Debit\n";
		 String result = "";
		 for (Transaction t: list.getList()) {
			 result += t.toString() + "\n";
		 }
		 
		 assertEquals(correct, result);
	}
}

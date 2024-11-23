package team13.fft.datastore;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import team13.fft.model.Transaction;
import team13.fft.model.TransactionList;

public class TransactionWriterTest {
	TransactionList list;
	String fileName;
	
	@BeforeEach
	void setUp() {
		fileName = "./src/test/java/team13/fft/resources/BankStatementSample.xlsx";
		DataReader<Transaction> reader = new TransactionReader(fileName);
		list = new TransactionList(reader);
	}

	@Test
	void testUpload() {
		DataWriter writer = new TransactionWriter(fileName, list);
		boolean done = writer.upload();
		assertEquals(true, done);
	}

}

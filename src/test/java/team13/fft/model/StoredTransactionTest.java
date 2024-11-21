package team13.fft.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;

//Author: S. Allahviranlou
public class StoredTransactionTest {
	@Test
	void testConstructor()
	{
		LocalDate date = LocalDate.now();
		
		StoredTransaction testTransaction = new StoredTransaction(date,"Shoppers Drug Mart",125.0,true,250,false);
		LocalDate testDate = testTransaction.getDate();
		String testDes = testTransaction.getDescription();
		double testVal = testTransaction.getValue();
		boolean testIsCredit = testTransaction.getIsCredit();
		int testPoints = testTransaction.getPoints();
		boolean testIsRepeated = testTransaction.getIsRepeated();
		
		assertEquals(testDate,date);
		assertEquals(testDes,"Shoppers Drug Mart");
		assertEquals(testVal,125.0);
		assertEquals(testIsCredit,true);	
		
	}
}

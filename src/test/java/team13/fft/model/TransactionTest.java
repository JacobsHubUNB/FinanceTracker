package team13.fft.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;

//Author: S. Allahviranlou
public class TransactionTest {
	@Test
	void testConstructor()
	{
		LocalDate date = LocalDate.now();
		Transaction testTransaction = new Transaction(date,"Sobeys",25.0,true);
		LocalDate testDate = testTransaction.getDate();
		String testDes = testTransaction.getDescription();
		double testVal = testTransaction.getValue();
		boolean testIsCredit = testTransaction.getIsCredit();
		
		assertEquals(testDate,date);
		assertEquals(testDes,"Sobeys");
		assertEquals(testVal,25.0);
		assertEquals(testIsCredit,true);	
	}
}

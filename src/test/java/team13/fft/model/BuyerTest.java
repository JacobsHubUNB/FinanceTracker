// Author: E Forward

package team13.fft.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class BuyerTest {

	@Test
	void testConstructor() {
		Buyer buyer = new Buyer("B", "Eric", "Forward");
		String ID = buyer.getId();
		String firstName = buyer.getFirstName();
		String lastName = buyer.getLastName();
		
		assertEquals("B", ID);
		assertEquals("Eric", firstName);
		assertEquals("Forward", lastName);
		
		buyer.setFirstName("Sam");
		buyer.setLastName("Kyataka");
		
		assertNotEquals("Sam", firstName);
		assertNotEquals("Kyataka", lastName);
		
		firstName = buyer.getFirstName();
		lastName = buyer.getLastName();
		
		assertEquals("Sam", firstName);
		assertEquals("Kyataka", lastName);
	}

}

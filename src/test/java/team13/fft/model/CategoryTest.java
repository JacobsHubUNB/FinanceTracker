// Author: E Forward

package team13.fft.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CategoryTest {

	@Test
	void testConstructor() {
		Category c = new Category("Gas");
		String l = c.getLabel();
		assertEquals("Gas", l);
		
		c.setLabel("Groceries");
		
		assertNotEquals("Groceries", l);
		
		l = c.getLabel();
		
		assertEquals("Groceries", l);
	}

}

package team13.fft.model;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import team13.fft.datastore.DataReader;
import team13.fft.datastore.DataWriter;
import team13.fft.datastore.ObjectReader;
import team13.fft.datastore.ObjectWriter;

public class BuyerListTest {
	@Test
	void TestConstructor() {
		Buyer b1 = new Buyer("SK12", "Sam", "Kyataka");
		Buyer b2 = new Buyer("EK", "Ethan", "Khan");
		Buyer b3 = new Buyer("KS", "Kate", "Smith");
		
		String file = "./src/test/java/team13/fft/resources/BuyerListTest.dat";
		DataReader<Buyer> reader1 = new ObjectReader<Buyer>(file);
		BuyerList list1 = new BuyerList(reader1);
		int size1 = list1.getList().size();
		if(size1 == 0) {
			list1.addBuyer(b1);
			list1.addBuyer(b2);
			list1.addBuyer(b3);
		}
		size1 = list1.getList().size();
		
		DataWriter writer = new ObjectWriter<Buyer, BuyerList>(file, list1);
		writer.upload();
		DataReader<Buyer> reader2 = new ObjectReader<Buyer>(file);
		BuyerList list2 = new BuyerList(reader2);
		int size2 = list2.getList().size();
		
		assertEquals(size1, size2);
		
	}
}

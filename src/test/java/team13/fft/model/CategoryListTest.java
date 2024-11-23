package team13.fft.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import team13.fft.datastore.DataReader;
import team13.fft.datastore.DataWriter;
import team13.fft.datastore.ObjectReader;
import team13.fft.datastore.ObjectWriter;

class CategoryListTest {

	@Test
	void testConstructor() {
		Category c1 = new Category("Gas");
		Category c2 = new Category("Grocery");
		Category c3 = new Category("Dinner");
		Category c4 = new Category("House");
		
		String file = "./src/test/java/team13/fft/resources/CategoryListTest.dat";
		DataReader<Category> reader1  = new ObjectReader<Category>(file);
		CategoryList list1 = new CategoryList(reader1);
		int size1 = list1.getList().size();
		if (size1 == 0) {
			list1.addCategory(c1);
			list1.addCategory(c2);
			list1.addCategory(c3);
			list1.addCategory(c4);
		}
		size1 = list1.getList().size();
		
		String l1 = c1.getLabel();
		String l2 = c2.getLabel();
		String l3 = c3.getLabel();
		String l4 = c4.getLabel();
		
		DataWriter writer = new ObjectWriter<Category, CategoryList>(file, list1);
		writer.upload();
		
		DataReader<Category> reader2  = new ObjectReader<Category>(file);
		CategoryList list2 = new CategoryList(reader2);
		int size2 = list1.getList().size();
		
		String cl1 = list2.getList().get(0).getLabel();
		String cl2 = list2.getList().get(1).getLabel();
		String cl3 = list2.getList().get(2).getLabel();
		String cl4 = list2.getList().get(3).getLabel();
		
		assertEquals(size1, size2);
		assertEquals(l1,cl1);
		assertEquals(l2,cl2);
		assertEquals(l3,cl3);
		assertEquals(l4,cl4);
	}
}

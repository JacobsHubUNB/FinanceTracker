//Authors: E Forward, S Kyataka

package team13.fft.model;

import java.util.ArrayList;
import team13.fft.datastore.DataReader;

//Author: Eric and Sam
public class CategoryList implements ObjectList<Category> {

	private ArrayList<Category> listOfCategory;
	//Author: Sam and Eric
	public CategoryList (DataReader<Category> reader) {
		listOfCategory = reader.load();
		if (listOfCategory == null) {
			listOfCategory = new ArrayList<>();
		}		
	}
	
	public void addCategory (Category category) {
		listOfCategory.add(category);
	}
	
	public boolean removeCategory (Category category) {
		return listOfCategory.remove(category);
	}
	//Author: Sam Kyataka
	public ArrayList<Category> getList() {
		ArrayList<Category> copy = new ArrayList<Category>(listOfCategory.size());
		for (int i = 0; i < listOfCategory.size(); i++) {
			Category cat = new Category(listOfCategory.get(i).getLabel());
			copy.add(cat);
		}
		return copy;
	}
}

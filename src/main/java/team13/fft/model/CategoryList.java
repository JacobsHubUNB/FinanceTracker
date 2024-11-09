package team13.fft.model;

import java.util.ArrayList;

public class CategoryList {

	private ArrayList<Category> listOfCategory;
	
	public CategoryList () {
		listOfCategory = new ArrayList<>();
	}
	
	public void addCategory (Category category) {
		listOfCategory.add(category);
	}
	
	public boolean removeCategory (Category category) {
		return listOfCategory.remove(category);
	}
	
	public ArrayList<Category> getCategoryList () {
		return listOfCategory;
	}
	
}

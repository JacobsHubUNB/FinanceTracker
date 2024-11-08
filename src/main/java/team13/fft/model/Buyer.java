// Author: E Forward

package team13.fft.model;

import java.util.ArrayList;

public class Buyer {
	
	private String Id;
	private String firstName;
	private String lastName;
	private ArrayList<String> tags;
	
	public Buyer (String Id, String firstName, String lastName) {
		this.Id = Id;
		this.firstName = firstName;
		this.lastName = lastName;
		tags = new ArrayList<>();
	}
	
	public String getId() {
		return Id;
	}
	
	public void addTag(String tag) {
		tags.add(tag);
	}
	
	public boolean removeTag(String tag) {
		return tags.remove(tag);
	}
	
	public ArrayList<String> getTagList () {
		return tags;
	}

}

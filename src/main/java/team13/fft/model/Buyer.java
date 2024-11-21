// Author: E Forward
// Author: Sam Kyataka

package team13.fft.model;

import java.io.Serializable;
import java.util.ArrayList;

@SuppressWarnings("serial")
public class Buyer implements Serializable{
	
	private final String ID;
	private String firstName;
	private String lastName;
	private ArrayList<String> tags;
<<<<<<< HEAD
	
	public Buyer (String Id, String firstName, String lastName) {
		this.ID = Id;
		this.firstName = firstName;
		this.lastName = lastName;
		tags = new ArrayList<>();
	}
	
	public String getId() {
		return ID;
	}
	
	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public void addTag(String tag) {
		tags.add(tag);
	}
	
	public boolean removeTag(String tag) {
		return tags.remove(tag);
	}
	//Author: Sam Kyataka
	public ArrayList<String> getTagList () {
		ArrayList<String> copy = new ArrayList<String>(tags.size());
		for (String tag: tags) {
			copy.add(tag);
		}
		return copy;
	}
}
=======

	// Author: E Forward
	public Buyer (String Id, String firstName, String lastName) {
		this.ID = Id;
		this.firstName = firstName;
		this.lastName = lastName;
		tags = new ArrayList<>();
	}

	// Author: E Forward
	public String getId() {
		return ID;
	}
	// Author: E Forward
	public String getFirstName() {
		return firstName;
	}
	// Author: E Forward
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	// Author: E Forward
	public String getLastName() {
		return lastName;
	}
	// Author: E Forward
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	// Author: E Forward
	public void addTag(String tag) {
		tags.add(tag);
	}
	// Author: E Forward
	public boolean removeTag(String tag) {
		return tags.remove(tag);
	}
	//Author: Sam Kyataka
	public ArrayList<String> getTagList () {
		ArrayList<String> copy = new ArrayList<String>(tags.size());
		for (String tag: tags) {
			copy.add(tag);
		}
		return copy;
	}
}

>>>>>>> branch 'D3A-Transactions' of git@github.com:myUNB-CSCourses/fft-s1t13.git

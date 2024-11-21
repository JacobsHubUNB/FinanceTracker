//Authors: E Forward, S Kyataka

package team13.fft.model;

import java.io.Serializable;

@SuppressWarnings("serial")
public class Category implements Serializable{

	private String label;
	
	public Category (String label) {
		this.label = label;
	}
	
	public void setLabel (String newLabel) {
		this.label = newLabel;
	}
	
	public String getLabel () {
		return label;
	}
	
}

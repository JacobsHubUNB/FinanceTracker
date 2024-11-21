// Authors: E Forward, S Kyataka

package team13.fft.model;

import java.util.ArrayList;
import team13.fft.datastore.DataReader;

import team13.fft.datastore.DataReader;

public class BuyerList implements ObjectList<Buyer> {

	private ArrayList<Buyer> buyerList;
	
	//Author: Sam and Eric
	public BuyerList (DataReader<Buyer> reader) {
		buyerList = reader.load();
		if (buyerList == null) {
			buyerList = new ArrayList<>();
		}
	}
	// Author: E Forward
	public void addBuyer (Buyer buyer) {
		buyerList.add(buyer);
	}
	// Author: E Forward
	public boolean removeBuyer(Buyer buyer) {
		return buyerList.remove(buyer);
	}
	//Author: Sam Kyataka
	public ArrayList<Buyer> getList() {
		ArrayList<Buyer> copy = new ArrayList<Buyer>(buyerList.size());
		for (int i = 0; i < buyerList.size(); i++) {
			Buyer oldBuyer = buyerList.get(i);
			Buyer newBuyer = new Buyer(oldBuyer.getId(), oldBuyer.getFirstName(), oldBuyer.getLastName());
			copy.add(newBuyer);
		}
		return copy;
	}	
}

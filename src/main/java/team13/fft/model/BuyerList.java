// Author: E Forward

package team13.fft.model;

import java.util.ArrayList;

public class BuyerList {

	private ArrayList<Buyer> buyerList;
	
	public BuyerList () {
		buyerList = new ArrayList<>();
	}
	
	public void addBuyer (Buyer buyer) {
		buyerList.add(buyer);
	}
	
	public boolean removeBuyer(Buyer buyer) {
		return buyerList.remove(buyer);
	}
	
	public ArrayList<Buyer> getBuyerList () {
		return buyerList;
	}
	
}

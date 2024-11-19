/**This class represents a Transaction without a  buyer assigned to it
 * @author Sinethemba Mdluli 3763790
 */
package team13.fft.model;

import java.time.LocalDate;

public class UnassignedTransaction  extends Transaction{
	public UnassignedTransaction(LocalDate date, String description, double value, boolean isCredit) {
		super( date, description,  value, isCredit);
	
	}
	

}

package Market_Place;
import java.util.*;
public class buyers extends User {

	private List<Products> cart;
    private List<Products> purchaseHistory;

	public buyers(String name, String UserID, String email, double Balance) {
		super(name, UserID, email, Balance);
		
		 cart = new ArrayList<>();
	        purchaseHistory = new ArrayList<>();
	}
	
	
		//Constructor
			public buyers(String name, String UserID, String email, double Balance, ArrayList cart,
					ArrayList purchasedHistory) {
				super(name, UserID, email, Balance);
				this.cart = cart;
				this.purchaseHistory = purchaseHistory;
			}
	
		//Getters
			public ArrayList getPurchaseHistory() {
				return (ArrayList) purchaseHistory;
			}
			
			public ArrayList getCart() {
				return (ArrayList) cart;
			}
		
	
		//Setters
			public void setPurchasedHistory(ArrayList purchasedHistory) {
				purchaseHistory = purchasedHistory;
			}
		
			public void setCart(ArrayList cart) {
				this.cart = cart;
			}



	
	
	
}

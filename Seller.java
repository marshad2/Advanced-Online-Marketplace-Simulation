package Market_Place;

import java.util.*;

public class Seller extends User{

	private List<Products> listedProducts;
	
	public Seller(String name, String UserID, String email, double Balance) {
		super(name, UserID, email, Balance);
		listedProducts = new ArrayList<>();
	}
	
		//getter	
			public ArrayList getListedProducts() {
					return (ArrayList) listedProducts;
			}
		//setter
			public void setListedProducts(ArrayList listedProducts) {
				listedProducts = listedProducts;
			}
			
		//Constructor	
			public Seller(String name, String UserID, String email, double Balance, ArrayList listedProducts) {
				super(name, UserID, email, Balance);
				listedProducts = listedProducts;
			}
			
			
	
}

package Market_Place;
import java.util.*;
public class MarketPlace {
	    private List<User> users;
	    private List<Products> products;
		private Products product;
		
		Scanner sc = new Scanner(System.in);

	    public void Marketplace() {
	        users = new ArrayList<>();
	        products = new ArrayList<>();
	    }

	    public void addUser(User user) {
	        users.add(user);
	    }

	    public void listProduct(Products product) {
	        this.product = product;
			products.add(product);
	    }

	    // Method to handle purchases
	    public void handlePurchase(Products product, buyers Buyer) {
	        product.buyProduct(Buyer);
	        Buyer.getCart().remove(product);
	    }
	    
	    public List<Products> getProducts() {
	        return products;
	    }

	    
	}


	  

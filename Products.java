package Market_Place;

public class Products {
	private String productID;
    private String productName;
    private double price;
    private String seller;


	  //Constructor  
	    public void Product(String productID, String productName, double price, String seller) {
	        this.productID = productID;
	        this.productName = productName;
	        this.price = price;
	        this.seller = seller;
	    }
	
	    //getter
	    public String getProductID() {
	        return productID;
	    }
	
	    public String getProductName() {
	        return productName;
	    }
	
	    public double getPrice() {
	        return price;
	    }
	    
	    
	    //Setter
		public void setProductID(String productID) {
			this.productID = productID;
		}
	
		public void setProductName(String productName) {
			this.productName = productName;
		}
	
		public void setPrice(double price) {
			this.price = price;
		}
	
		public void setSeller(String seller) {
			this.seller = seller;
		}

    
		//buyProduct(Buyer buyer) to simulate a product purchase
			
		 public void buyProduct(buyers Buyer) {
		        // Simulate product purchase, deduct the price from the buyer's balance, add to the seller's balance, etc.
		        if (Buyer.getBalance() >= price) {
		            Buyer.addFunds(-price);
		            Seller.addFunds(price);
		            Buyer.getPurchaseHistory().add(this);
		        } else {
		            System.out.println("Insufficient funds. Please add more funds to make the purchase.");
		        }
		    }
}



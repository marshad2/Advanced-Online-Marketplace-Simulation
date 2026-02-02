package Market_Place;

public class User {
	private String UserID;
	private String email;
	private static double balance = 0.0;
	private String name;
	
	//getters
	public String getuserID() {
		return UserID;
	}
	
	public String getEmail() {
		return email;
	}
	
	public double getBalance() {
		return balance;
	}
	
	public String getName() {
		return name;
	}
	
	//setters
	
	public void setuserID() {
		this.UserID = UserID;
		
	}
	
	public void setEmail() {
		this.email = email;
	}
	
	public void setBalance() {
		this.balance = balance;
	}
	
	public void setName() {
		this.name = name;
	}
	
    public static void addFunds(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(amount + " added to your balance. New balance: " + balance);
        } else {
            System.out.println("Invalid amount. Amount should be greater than 0.");
        }
    }

	// constructor
	public User(String name, String UserID, String email, double Balance) {
		super();
		this.name = name;
		this.UserID = UserID;
		this.balance = balance;
		this.email = email;
		
	}
}

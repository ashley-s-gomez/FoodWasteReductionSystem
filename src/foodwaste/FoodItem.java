package foodwaste;
import java.time.LocalDate;


public class FoodItem {
	private int id;
	private String name;
	private String category;
	private int quantity;
	private LocalDate expirationDate;
	private boolean wasted;
	
	public FoodItem( int id, String name, String category,
			int quantity, LocalDate expirationDate) {
		this.id = id;
		this.name = name;
		this.category = category;
		this.quantity = quantity;
		this.expirationDate = expirationDate;
		this.wasted = false;
	}
	
	public int getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}
	
	public String getCategory() {
		return category;
	}
	
	public int getQuantity() {
		return quantity;
	}
	
	public  LocalDate getExpirationDate() {
		return expirationDate;
	}
	
	public boolean isWasted() {
		return wasted;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void setCategory(String category) {
		this.category = category;
	}
	
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
	public void setExpirationDate(LocalDate expirationDate) {
		this.expirationDate = expirationDate;
	}
	
	public void setWasted(boolean wasted) {
		this.wasted = wasted;
	}
	
	
	@Override
	public String toString() {
		return "ID:" + id
				+ ",Name: " + name
				+ ", Expiration: " + expirationDate
				+ ", Quantity: " + quantity;
		
	}
	
}

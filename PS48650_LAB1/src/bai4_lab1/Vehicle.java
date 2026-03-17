package bai4_lab1;

public class Vehicle {
	private String id;
	private String name;
	protected double price;
	public Vehicle(String id, String name, double price) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
	}
	public String getId() {
		return id;
	}
	public boolean setId(String id) {
		if(id != null && !id.trim().isEmpty()) {
			this.id = id;
			return true;
		}
		return false;
		
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getPrice() {
		return price;
	}
	public boolean setPrice(double price) {
		 if (price >= 0) {
		this.price = price;
		return true;
		 }
		 return false;
	}
	public double finalPrice() {
		return price;
	}
	
	
	@Override
	public String toString() {
		return "Vehicle [id=" + id + ", name=" + name + ", price=" + price + ", finalPrice()=" + finalPrice() + "]";
	}
	

}

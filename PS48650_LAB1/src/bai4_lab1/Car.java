package bai4_lab1;

public class Car extends Vehicle{
	private double tax;
	private double insurance;
	public Car(String id, String name, double price, double tax, double insurance) {
		super(id, name, price);
		this.tax = tax;
		this.insurance = insurance;
		
	}
	@Override
	public double finalPrice() {
	return price + tax + insurance;
	}
		
				
	
	
}

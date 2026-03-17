package bai4_lab1;

public class Bike extends Vehicle{
    private double maintenanceCost;

	public Bike(String id, String name, double price, double maintenanceCost) {
		super(id, name, price);
		this.maintenanceCost = maintenanceCost;
	}

	@Override
	public double finalPrice() {
		return price +  maintenanceCost;
	}
	
    
	

}

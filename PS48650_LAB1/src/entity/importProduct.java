package entity;

/**
 * 
 */
public class importProduct extends PRODUCT {
	private double importTaxRate;
	private double shippingfee;
	
	public importProduct(String id, String name, double basePrice,double importTaxRate, double shippingfee) {
		super(id,name,basePrice);
		this.setImportTaxRate(importTaxRate);
		this.setShippingfee(shippingfee);
	}

	public double getImportTaxRate() {
		return importTaxRate;
	}
	
	public boolean setImportTaxRate(double importTaxRate) {
		if(importTaxRate >=0 && importTaxRate <=1) {
		this.importTaxRate = importTaxRate;
		return true;}
		return false;
	}
	public double getShippingfee() {
		return shippingfee;
	}
	public boolean setShippingfee(double shippingfee) {
		if(shippingfee >=0) {
		this.shippingfee = shippingfee;
		return true;}
		return false;
		
	}
	@Override
	public double finalPrice() {
		// TODO Auto-generated method stub
		return super.finalPrice() +super.finalPrice()*this.importTaxRate+this.shippingfee;
	}
	@Override
	public String toString() {
		return super.toString() + " ImportedProduct [importTaxRate=" + importTaxRate + ", shippingFee=" + shippingfee + ", finalPrice()="
				+ finalPrice() + "]";
	}
	
	

}

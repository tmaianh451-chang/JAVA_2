package bai4_lab1;

import java.util.ArrayList;

public class main_bai4_lab1 {
	public static void main(String[] args) {
		 ArrayList<Vehicle> list = new ArrayList<>();
		  	list.add(new Car("C1", "Toyota", 500000, 50000, 30000));
	        list.add(new Car("C2", "Honda", 450000, 40000, 25000));
	        list.add(new Bike("B1", "Yamaha", 200000, 10000));
	        list.add(new Bike("B2", "Suzuki", 180000, 8000));
	        list.add(new Car("C3", "BMW", 800000, 100000, 50000));
	        Vehicle max = list.get(0);

	        for (Vehicle v : list) {
	            System.out.println(v);
	            if (v.finalPrice() > max.finalPrice()) {
	                max = v;
	            }
	        }

	        System.out.println("\nXe giá cao nhất:");
	        System.out.println(max);
	       

}
}

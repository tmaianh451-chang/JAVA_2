package SLIDE1;

import java.util.ArrayList;

public class SLIDE_1 {
	public static void main(String[] args) {
				 ArrayList<Animal> listAnimal = new ArrayList<>();

				    listAnimal.add(new Dog("Lu",3));
				    listAnimal.add(new Cat("Na",1));

				    for(Animal a : listAnimal) {
				        a.eat();
				        a.sleep();

				        if(a instanceof Dog d) {
				            d.bark();
				        } 
				        else if(a instanceof Cat c) {
				           c.meow();
				        }
				    }
						}
	}
					
			//MayTinh maytinh=new MayTinh();
			//	System.out.println(maytinh.tinhTong(4, 5));
			//	System.out.println(maytinh.tinhTong(4.5, 5));
			//	System.out.println(maytinh.tinhTong(10, 10, 10));
				
		        //System.out.println("02 ps48650 Tran Thi Mai Anh");
		       // Xe xe=new Xe();
		       // xe.setHangXe("Honda");
		       // xe.setNamSanXuat(2025);
		        //System.out.println(xe.toString());
		        //Xe xe2=new Xe("toyata",2000)  ;
		        
		    
		    



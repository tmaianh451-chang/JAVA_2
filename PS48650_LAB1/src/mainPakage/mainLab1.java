package mainPakage;

import java.util.ArrayList;

import dao.ProductDao;
import entity.PRODUCT;
import entity.importProduct;

public class mainLab1 {
	public static void main(String[] args) {
		ArrayList<PRODUCT> listProducts =new ArrayList<PRODUCT>();
		PRODUCT p1= new PRODUCT("Ao01","Ao thun",10);
		listProducts.add(p1);
		listProducts.add(new PRODUCT("áo02","áo sơ mi",10));
		listProducts.add(new importProduct("Q01", "Quần jean", 15, 15, 10));
		listProducts.add(new importProduct("Q02", "Quần jean", 15, 10, 10));
		listProducts.add(new importProduct("Q03","Quần jean", 34, 0.1, 10));
		ProductDao p2=new ProductDao();
		p2.NewProduct();
		listProducts.addAll(p2.getList());
		for(PRODUCT p:listProducts) {
			System.out.println(p.toString());
			
		
	
		
	}
	}

}

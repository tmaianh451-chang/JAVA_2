package dao;

import java.util.ArrayList;
import java.util.Scanner;
import entity.PRODUCT;

public class ProductDao {
    private ArrayList<PRODUCT> list = new ArrayList<>();
    Scanner s = new Scanner(System.in);

    public void NewProduct() {
        PRODUCT p = new PRODUCT();

        String id;
        System.out.println("Nhập ID: ");
        do {
            id = s.nextLine();
        } while (!p.setId(id));

        System.out.println("Nhập name: ");
        p.setName(s.nextLine());

        double basePrice;
        System.out.println("Nhập BasePrice: ");
        do {
            basePrice = s.nextDouble();
        } while (!p.setBasePrice(basePrice));
        s.nextLine(); // tránh lỗi

        // 👉 LƯU VÀO DANH SÁCH
        list.add(p);
    }

    public ArrayList<PRODUCT> getList() {
        return list;
    }
}

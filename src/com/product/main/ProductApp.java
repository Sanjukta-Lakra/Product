package com.product.main;

import java.util.List;

import com.product.bean.Product;
import com.product.service.ProductDao;
import com.product.service.ProductDaoImpl;

public class ProductApp
{
    public static void main(String[] args)
    {
        ProductDao product = new ProductDaoImpl();

        while(true)
        {
            IO.println("===== PRODUCT MANAGEMENT SYSTEM =====");
            IO.println("1. Add Product");
            IO.println("2. View Product by ID");
            IO.println("3. View All Products");
            IO.println("4. Update Product");
            IO.println("5. Delete Product");
            IO.println("6. Exit");

            int choice = Integer.parseInt(IO.readln("Enter choice: "));

            switch(choice)
            {
                case 1:
                {
                    int id = Integer.parseInt(IO.readln("Enter id: "));
                    String name = IO.readln("Enter name: ");
                    double price = Double.parseDouble(IO.readln("Enter price: "));
                    int quantity = Integer.parseInt(IO.readln("Enter quantity: "));

                    product.addProduct(new Product(id,name,price,quantity));
                    break;
                }

                case 2:
                {
                    int id = Integer.parseInt(IO.readln("Enter id: "));

                    Product p = product.getProductById(id);

                    if(p != null)
                        System.out.println(p);
                    else
                        System.out.println("Product not found");

                    break;
                }

                case 3:
                {
                    List<Product> list = product.getAllProducts();

                    for(Product pr : list)
                        System.out.println(pr);

                    break;
                }

                case 4:
                {
                    int id = Integer.parseInt(IO.readln("Enter id: "));
                    String name = IO.readln("Enter name: ");
                    double price = Double.parseDouble(IO.readln("Enter price: "));
                    int quantity = Integer.parseInt(IO.readln("Enter quantity: "));

                    product.updateProduct(new Product(id,name,price,quantity));
                    break;
                }

                case 5:
                {
                    int id = Integer.parseInt(IO.readln("Enter id: "));
                    product.deleteProduct(id);
                    break;
                }

                case 6:
                {
                    System.out.println("Application Closed");
                    System.exit(0);
                }

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
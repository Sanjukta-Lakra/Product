package com.product.service;

import java.util.List;
import com.product.bean.Product;

public interface ProductDao
{
    void addProduct(Product p);
    void updateProduct(Product p);
    void deleteProduct(int id);
    Product getProductById(int id);
    List<Product> getAllProducts();
}
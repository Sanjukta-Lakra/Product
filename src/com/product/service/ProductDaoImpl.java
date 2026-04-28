package com.product.service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.product.bean.Product;

public class ProductDaoImpl implements ProductDao
{
	Connection con = null;

    public ProductDaoImpl()
    {
    	    try
        {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe",
                    "SANJUKTA",
                    "SANJU");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    public void addProduct(Product p)
    {
        try
        {
            PreparedStatement ps = con.prepareStatement(
                    "insert into product values(?,?,?,?)");

            ps.setInt(1, p.getId());
            ps.setString(2, p.getName());
            ps.setDouble(3, p.getPrice());
            ps.setInt(4, p.getQuantity());

            ps.executeUpdate();

            System.out.println("Product Added");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    public void updateProduct(Product p)
    {
        try
        {
            PreparedStatement ps = con.prepareStatement(
                    "update product set name=?,price=?,quantity=? where id=?");

            ps.setString(1, p.getName());
            ps.setDouble(2, p.getPrice());
            ps.setInt(3, p.getQuantity());
            ps.setInt(4, p.getId());

            ps.executeUpdate();

            System.out.println("Product Updated");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    public void deleteProduct(int id)
    {
        try
        {
            PreparedStatement ps = con.prepareStatement(
                    "delete from product where id=?");

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Product Deleted");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
    
    public Product getProductById(int id)
    {
        Product p = null;

        try
        {
            PreparedStatement ps = con.prepareStatement(
                    "select * from product where id=?");

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if(rs.next())
            {
                p = new Product(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getDouble(3),
                        rs.getInt(4));
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }

        return p;
    }

    public List<Product> getAllProducts()
    {
        List<Product> list = new ArrayList<>();

        try
        {
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("select * from product");

            while(rs.next())
            {
                Product p = new Product(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getDouble(3),
                        rs.getInt(4));

                list.add(p);
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }

        return list;
    }
}
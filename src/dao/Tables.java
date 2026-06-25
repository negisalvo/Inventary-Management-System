/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.Statement;
import javax.swing.JOptionPane;

/**
 *
 * @author binya
 */
public class Tables {

    public static void main(String[] args) {
        Connection con = null;
        Statement st = null;
        try {
            con = connectionProvider.getCon();
            st = con.createStatement();
            //   st.executeUpdate("create table appuser (appuser_pk int auto_increment primary key,userrole varchar(50),name varchar(200),mobilnumber varchar(15),email varchar(200),password varchar (50),address varchar (200),status varchar (50))");
            //   st.executeUpdate("insert into appuser (userrole,name,mobilenumber,email,password,address,status) values ('SuperAdmin','Super Admin','12345','superadmin@gmail.com','admin','ethio','Active')");
            // st.executeUpdate("create table Category (category_pk int auto_increment primary key,name varchar(200))");

            //st.executeUpdate("create table product (product_pk int auto_increment primary key,name varchar(200),quantity int,price int,description varchar(500),category_fk int)");
            // st.executeUpdate("create table customer (customer_pk int auto_increment primary key,name varchar(200),mobilenumber varchar (15),email varchar(200))");
            st.executeUpdate("create table orderdetail (order_pk int auto_increment primary key,orderId varchar (200),customer_fk int,orderDate varchar(200),totalpaid int)");
            JOptionPane.showMessageDialog(null, "table crated succefully");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        } finally {
            try {
                con.close();
                st.close();
            } catch (Exception e) {
            }
        }

    }

}

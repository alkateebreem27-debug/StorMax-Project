/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject19;

/**
 *
 * @author mac-pc
 */
public class Mavenproject19 {

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new  Runnable(){
        public void run (){
             
            new LoginFrame().setVisible(true);
           new ProductsFrame().setVisible(true);  
               new SuppliersFram().setVisible(true);
            new ProductStockFarme().setVisible(true);
           new DashboardFrame().setVisible(true); 
        }
    });
    }
    
}

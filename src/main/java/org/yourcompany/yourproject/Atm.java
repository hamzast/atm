/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package org.yourcompany.yourproject;

/**
 *
 * @author alumne
 */
public class Atm {

    public static void main(String[] args) {
       
      compte c1 = new compte();
      c1.setNum("ES1234567890");
      c1.setSaldo(1000);
      c1.setInteresanual(5);
      
      
      compte c2 = new compte();
      c2.setNum("ES0987654321");
      c2.setSaldo(210);


    
    

c1.ingresar(300.0);
c1.retirar(200.0);
c1.transferencia(100, c2);
c1.interesf();
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package izan.torrico;

/**
 *
 * @author torri
 */
public class Account {
   public int number;
   public double balance;
   public String holder;
 
   public Account(int number, double saldo,String titular){
       this.number = number;
       this.balance = saldo;
       this.holder = titular;
   }
   
   private int getNumber(){
       return number;
   }
    

    private double getBalance(){
       return balance;
    }
        
    
    private String getHolder(){
        return holder;
    }
    private void setBalance(Account Balance){
        this.balance = balance;
    }
        
    
        
    
    private void setHolder(Client holder){
        this.holder = holder;
}
    }

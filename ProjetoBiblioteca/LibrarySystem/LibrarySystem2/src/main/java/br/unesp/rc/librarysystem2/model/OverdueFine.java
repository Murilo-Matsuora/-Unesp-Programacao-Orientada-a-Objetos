/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.unesp.rc.librarysystem2.model;

/**
 *
 * @author muril
 */
public class OverdueFine {
    private float price;
    private String paid;

    public OverdueFine() {
    }

    public OverdueFine(float price, String paid) {
        this.price = price;
        this.paid = paid;
    }
    
    

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public String getPaid() {
        return paid;
    }

    public void setPaid(String paid) {
        this.paid = paid;
    }

    public static float calculateFine(long delayInDays){
        return (10+(2*Math.abs(delayInDays)));
    }

    

    
    
    
}

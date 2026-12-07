/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package skydrop.skydrop;

/**
 *
 * @author tamimhosen
 */
public class Parcel {

    private String id;
    private double weight;
    private String destination;
    private Customer customer;

    public Parcel(String i, double w, String d, Customer c) {
        this.id = i;
        if (w > 0) {
            this.weight = w;
        }
        this.destination = d;
        this.customer = c;
    }

    public String getId() {
        return id;
    }

    public double getWeight() {
        return weight;
    }

    public Customer getCustomer() {
        return customer;
    }
    
        public String getDestination() {
        return destination;
    }
    
    
}   
    
    


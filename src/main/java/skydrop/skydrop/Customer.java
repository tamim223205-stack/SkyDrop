/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package skydrop.skydrop;

/**
 *
 * @author tamimhosen
 */
public class Customer {
  
    private String name;
    private String phone = "Not given";

    public Customer(String n, String p) {
        this.name = n;
        if (p.length() == 11) {
            this.phone = p;
        }
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }
}
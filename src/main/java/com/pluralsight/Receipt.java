package com.pluralsight;

public class Receipt {
    public static void main(String[] args) {

        String itemName = "Cookies";
        double itemCost = 4.99;
        int quantity = 3;

        System.out.println("You bought " + quantity + " " + itemName + " for $" + (quantity * itemCost));
    }
}

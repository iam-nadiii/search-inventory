package com.pluralsight;

import java.util.ArrayList;

public class Item {
    private String name;
    private int itemId;
    private double price;
    public static ArrayList<Item> myItemsArray = new ArrayList<>();


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public static void getInventory(){
        for(Item item: myItemsArray) {
            System.out.println("{ Item name: " + item.getName() + ", ID: " + item.getItemId() + ", Price: $" +
                    item.getPrice() + " }");
        }
    }

    public void createItem(String name, int id, double price){

    }


}

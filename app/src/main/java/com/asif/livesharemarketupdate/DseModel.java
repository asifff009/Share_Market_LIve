package com.asif.livesharemarketupdate;

public class DseModel {

    String name, price, price_change, percent;

    public DseModel(String name, String price, String price_change, String percent) {
        this.name = name;
        this.price = price;
        this.price_change = price_change;
        this.percent = percent;
    }

    public String getName() { return name; }
    public String getPrice() { return price; }
    public String getPrice_change() { return price_change; }
    public String getPercent() { return percent; }
}
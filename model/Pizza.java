package model;

import interfaces.*;


public class Pizza implements MenuItem {
    private final String name;
    private final double price;
    private final boolean extraCheese;

    public Pizza(String name, double price, boolean extraCheese) {
        this.name = name;
        this.price = price;
        this.extraCheese = extraCheese;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public boolean hasExtraCheese() {
        return extraCheese;
    }

    @Override
    public void accept(MenuItemVisitor visitor) {
        visitor.visit(this);
    }
}

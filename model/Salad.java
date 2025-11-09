package model;

import interfaces.*;


public class Salad implements MenuItem {
    private final String name;
    private final double price;
    private final boolean hasDressing;

    public Salad(String name, double price, boolean hasDressing) {
        this.name = name;
        this.price = price;
        this.hasDressing = hasDressing;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public boolean hasDressing() {
        return hasDressing;
    }

    @Override
    public void accept(MenuItemVisitor visitor) {
        visitor.visit(this);
    }
}

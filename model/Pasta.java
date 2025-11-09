package model;

import interfaces.*;


public class Pasta implements MenuItem {
    private final String name;
    private final double price;
    private final boolean glutenFree;

    public Pasta(String name, double price, boolean glutenFree) {
        this.name = name;
        this.price = price;
        this.glutenFree = glutenFree;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public boolean isGlutenFree() {
        return glutenFree;
    }

    @Override
    public void accept(MenuItemVisitor visitor) {
        visitor.visit(this);
    }
}

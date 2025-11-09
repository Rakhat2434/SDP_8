package main;

import interfaces.MenuItem;
import model.*;
import visitor.*;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<MenuItem> order = List.of(
                new Pizza("Pepperoni", 10.0, true),
                new Pasta("Carbonara", 8.5, false),
                new Salad("Caesar", 6.0, true)
        );

        // 1️⃣ Print descriptions
        DescriptionPrinterVisitor descriptionVisitor = new DescriptionPrinterVisitor();
        order.forEach(item -> item.accept(descriptionVisitor));

        // 2️⃣ Calculate total price
        PriceCalculatorVisitor priceVisitor = new PriceCalculatorVisitor();
        order.forEach(item -> item.accept(priceVisitor));

        System.out.printf("%nTotal price: %.2f%n", priceVisitor.getTotal());
    }
}

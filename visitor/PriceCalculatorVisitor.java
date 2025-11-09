package visitor;

import interfaces.MenuItemVisitor;
import model.Pasta;
import model.Pizza;
import model.Salad;

public class PriceCalculatorVisitor implements MenuItemVisitor {
    private double total = 0;

    @Override
    public void visit(Pizza pizza) {
        total += pizza.getPrice();
    }

    @Override
    public void visit(Pasta pasta) {
        total += pasta.getPrice();
    }

    @Override
    public void visit(Salad salad) {
        total += salad.getPrice();
    }

    public double getTotal() {
        return total;
    }
}

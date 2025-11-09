package interfaces;

import model.Pizza;
import model.Pasta;
import model.Salad;

public interface MenuItemVisitor {
    void visit(Pizza pizza);
    void visit(Pasta pasta);
    void visit(Salad salad);
}

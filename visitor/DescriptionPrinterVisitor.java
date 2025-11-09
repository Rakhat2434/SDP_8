package visitor;

import interfaces.MenuItemVisitor;
import model.Pasta;
import model.Pizza;
import model.Salad;

public class DescriptionPrinterVisitor implements MenuItemVisitor {

    @Override
    public void visit(Pizza pizza) {
        System.out.printf("Pizza: %s | Base: %.2f | Extra Cheese: %s%n",
                pizza.getName(), pizza.getPrice(),
                pizza.hasExtraCheese() ? "Yes" : "No");
    }

    @Override
    public void visit(Pasta pasta) {
        System.out.printf("Pasta: %s | Base: %.2f | Gluten-free: %s%n",
                pasta.getName(), pasta.getPrice(),
                pasta.isGlutenFree() ? "Yes" : "No");
    }

    @Override
    public void visit(Salad salad) {
        System.out.printf("Salad: %s | Base: %.2f | Dressing: %s%n",
                salad.getName(), salad.getPrice(),
                salad.hasDressing() ? "Yes" : "No");
    }
}

package interfaces;


public interface MenuItem {
    void accept(MenuItemVisitor visitor);
}

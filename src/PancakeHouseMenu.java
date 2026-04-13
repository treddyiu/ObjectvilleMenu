import java.util.ArrayList;
import java.util.Iterator;

public class PancakeHouseMenu implements Iterators{
    ArrayList<MenuItem> menuItems;

    public PancakeHouseMenu() {
        menuItems = new ArrayList<>();

        addItem("K&B's Pancake Breakfast", "Pancakes with scrambled eggs, and toast", 2.99);
        addItem("Regular Pancake Breakfast", "Pancakes with fried eggs, sausage", 2.99);
        addItem("Blueberry Pancakes", "Pancakes made with fresh blueberries", 3.49);
        addItem("Waffles", "Waffles with blueberries or strawberries", 3.59);
    }

    public void addItem(String name, String description, double price) {
        MenuItem menuItem = new MenuItem(name, description, price);
        menuItems.add(menuItem);
    }

    public ArrayList<MenuItem> getMenuItems() {
        return menuItems;
    }


    @Override
    public Iterator createIterator() {
        return new PancakeHouseMenuIterator(menuItems);
    }
}

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class CafeMenu implements Iterators{
    HashMap<String, MenuItem> menuItems = new HashMap<String, MenuItem>();

    public CafeMenu() {
        addItem("Veggie Burger and Air Fries",
                "Veggie burger on a whole wheat bun, lettuce, tomato, and fries",
                 3.99);
        addItem("Soup of the day",
                "A cup of the soup of the day, with a side salad",
                3.69);
        addItem("Burrito",
                "A large burrito, with whole pinto beans, salsa, guacamole",
                4.29);
    }

    public void addItem(String name, String description, double price){
        MenuItem menuItem = new MenuItem(name, description, price);
        menuItems.put(menuItem.getName(), menuItem);
    }

    public Map<String, MenuItem> getItems() {
        return menuItems;
    }

    @Override
    public Iterator createIterator() {
        return new CafeMenuIterator(menuItems);
    }
}
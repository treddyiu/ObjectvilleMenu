import java.util.ArrayList;
import java.util.Iterator;

public class DinerMenu implements Iterators{
    static final int MAX_ITEMS = 6;
    int numberOfItems = 0;
    MenuItem[] menuItems;
    boolean alternating;

    public void setAlternating(boolean alternating) {
        this.alternating = alternating;
    }

    public DinerMenu() {
        alternating = false;
        menuItems = new MenuItem[MAX_ITEMS];

        addItem("Vegetarian BLT", "(Fakin') Bacon with lettuce & tomato on whole wheat", 2.99);
        addItem("BLT", "Bacon with lettuce & tomato on whole wheat", 2.99);
        addItem("Soup of the day", "A bowl of the soup of the day, with side salad", 3.29);
        addItem("Hot Dog", "A hot dog, with sauerkraut, relish, and cheese", 3.05);
        addItem("Steamed Veggies and Brown Rice", "A medley of steamed vegetables over brown rice", 3.99);
    }

    public void addItem(String name, String description, double price) {
        if (numberOfItems >= MAX_ITEMS) {
            System.err.println("Sorry, menu is full!");
        } else {
            menuItems[numberOfItems] = new MenuItem(name, description, price);
            numberOfItems++;
        }
    }

    public MenuItem[] getMenuItems() {
        return menuItems;
    }


    @Override
    public Iterator createIterator() {
        if(alternating){
            return new AlternatingDinerMenuIterator(menuItems);
        } else{
            return new DinerMenuIterator(menuItems);
        }

    }
}
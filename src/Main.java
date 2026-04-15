import java.awt.MenuItem;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        MenuComponent pancakeHouseMenu = new Menu("PANCAKE_HOUSE", "Delicious breakfast and brunch!");
        DinerMenu dinerMenu = new DinerMenu();
        CafeMenu cafeMenu = new CafeMenu();
        Waitress waitress = new Waitress(null);
        Waitress waitress2 = new Waitress(null);
        waitress.printMenu();
        dinerMenu.setAlternating(true);
        waitress2.printMenu();


    }


}
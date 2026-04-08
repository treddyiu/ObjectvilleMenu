import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        PancakeHouseMenu pancakeHouseMenu = new PancakeHouseMenu();
        DinerMenu dinerMenu = new DinerMenu();

        ArrayList<MenuItem> breakfastItems = pancakeHouseMenu.getMenuItems();
        MenuItem[] lunchItems = dinerMenu.getMenuItems();

        System.out.println("OBJECTVILLE MENU\n----\nBREAKFAST (ArrayList)");
        for (int i = 0; i < breakfastItems.size(); i++) {
            MenuItem m = breakfastItems.get(i);
            printItem(m);
        }

        System.out.println("\nLUNCH (Array)");
        for (int i = 0; i < lunchItems.length; i++) {
            MenuItem m = lunchItems[i];
            if (m != null) {
                printItem(m);
            }
        }
    }

    private static void printItem(MenuItem m) {
        System.out.println(m.getName() + " $" + m.getPrice());
        System.out.println("   " + m.getDescription());
    }
}
import java.util.Iterator;

public class Waitress {
    private PancakeHouseMenu p_menu;
    private DinerMenu d_menu;
    private CafeMenu cafeMenu;

    public Waitress(PancakeHouseMenu pancakeMenu, DinerMenu dinerMenu, CafeMenu cafeMenu){
        this.p_menu = pancakeMenu;
        this.d_menu = dinerMenu;
        this.cafeMenu = cafeMenu;
    }


    private void printItems(Iterator iterator) {
        while(iterator.hasNext()){
            MenuItem m = (MenuItem) iterator.next();
            System.out.println(m.getName() + " $" + m.getPrice());
            System.out.println("   " + m.getDescription());
        }






    }

    void printMenu(){
        System.out.println("OBJECTVILLE MENU\n----\nBREAKFAST (ArrayList)");
        printItems(p_menu.createIterator());
        System.out.println("\nLUNCH (Array)");
        printItems(d_menu.createIterator());
        System.out.println("\nCAFE(HashMap)");
        printItems(cafeMenu.createIterator());

    }

}

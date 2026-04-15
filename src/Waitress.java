import java.util.Iterator;

public class Waitress {
    private PancakeHouseMenu p_menu;
    private DinerMenu d_menu;
    private CafeMenu cafeMenu;
    private MenuComponent all_menus;

    public Waitress(MenuComponent allMenus){
        this.all_menus = allMenus;
    }


    private void printItems(Iterator iterator) {
        while(iterator.hasNext()){
            MenuItem m = (MenuItem) iterator.next();
            System.out.println(m.getName() + " $" + m.getPrice());
            System.out.println("   " + m.getDescription());
        }


    }

    void printMenu(){
        all_menus.print();
    }

}

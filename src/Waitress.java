import java.util.Iterator;

public class Waitress {
    private PancakeHouseMenu p_menu;
    private DinerMenu d_menu;

    public Waitress(PancakeHouseMenu pancakeMenu, DinerMenu dinerMenu){
        this.p_menu = pancakeMenu;
        this.d_menu = dinerMenu;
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

    }

}

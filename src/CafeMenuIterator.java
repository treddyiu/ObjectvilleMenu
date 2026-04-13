import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class CafeMenuIterator implements Iterator {
    Iterator menu;

    public CafeMenuIterator(HashMap<String, MenuItem> items){
        menu = items.values().iterator(); //only care abt values because those are the menu item objects
    }
    //look at slide abt iterator method for Collections objects
    @Override
    public boolean hasNext() {
        return menu.hasNext();
    }

    @Override
    public Object next() {
        return menu.next();
    }

    @Override
    public void remove(){
       menu.remove();
    }
}

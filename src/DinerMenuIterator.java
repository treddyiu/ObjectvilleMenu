import java.util.Iterator;

public class DinerMenuIterator implements Iterator {
    MenuItem[] menu;
    int position;

    public DinerMenuIterator(MenuItem[] items){
        this.menu = items;
        this.position = 0; //position represents current index
    }
    @Override
    public boolean hasNext() {
        //won't have next if current position is last position which would be length of array - 1
        if (position >= menu.length || menu[position] == null){
            return false;
        } else{
            return true;
        }
    }

    @Override
    public Object next() {//think more next up since no curr method
        MenuItem ans = menu[position];
        position += 1;
        return ans;
    }

    @Override
    public void remove(){
        if (position <= 0){
            throw new IllegalStateException("Can't remove an item until at least one next has been used!");
        } else{
            if (menu[position - 1] != null) {//assuming next was called, item position is actually - 1 not position, checks that item not already empty
                for (int i = position - 1; i < (menu.length - 1); i++) {
                    menu[i] = menu[i + 1]; //moving elements after gap in
                }
                menu[menu.length - 1] = null; //don't want dupes of last remaining item to be moved left
                position -= 1; //since curr position is now actually at index of position -= 1 since we moved it left
            }

        }
    }
}

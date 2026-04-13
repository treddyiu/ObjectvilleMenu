import java.util.ArrayList;

public class PancakeHouseMenuIterator implements Iterator{
    ArrayList<MenuItem> menu;
    int position;

    public PancakeHouseMenuIterator(ArrayList<MenuItem> items){
        this.menu = items;
        this.position = 0; //position represents current index
    }
    @Override
    public boolean hasNext() {
        //won't have next if current position is last position which would be length of array - 1
        if (position >= menu.size() || menu.get(position) == null){
            return false;
        } else{
            return true;
        }
    }

    @Override
    public Object next() {//think more next up since no curr method
        MenuItem ans = menu.get(position);
        position += 1;
        return ans;
    }
}

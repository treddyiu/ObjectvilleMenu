import java.awt.*;
import java.lang.reflect.Array;
import java.util.ArrayList;

public class MenuItem extends MenuComponent {
    private String name;
    private String description;
    private double price;
    private boolean vegetarian;

    public MenuItem(String name, String description, double price, boolean vegetarian) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.vegetarian = vegetarian;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public boolean isVegetarian() {
        return vegetarian;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public ArrayList<MenuItem> getItems(){
        ArrayList<MenuItem> ans = new ArrayList<>();
        ans.add(this);
        return ans;
    }

    @Override
    public void print(){
        System.out.println("Name: " + getName());
        System.out.println("Description" + getDescription());
        System.out.println("Price: " + getPrice());
        if(isVegetarian()){
            System.out.println("Vegetarian");
        }
    }



}
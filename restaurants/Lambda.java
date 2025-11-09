package restaurants;
import java.util.*;

class MenuItem {
    private String name;
    private double price;

    public MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return name + " - ₹" + price;
    }
}


public class Lambda {
    public static void main(String[] args) {
        List<MenuItem> menu = Arrays.asList(
            new MenuItem("Pizza", 300),
            new MenuItem("Burger", 200),
            new MenuItem("Pasta", 250),
            new MenuItem("Ice Cream", 120)
        );

        System.out.println("Menu before sorting:");
        menu.forEach(item -> System.out.println(item));

      
        menu.sort((a, b) -> Double.compare(b.getPrice(), a.getPrice()));

        System.out.println("\nMenu after sorting (High to Low):");
        menu.forEach(item -> System.out.println(item));
    }
}

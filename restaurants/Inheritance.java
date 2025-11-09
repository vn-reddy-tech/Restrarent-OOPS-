package restaurants;

class Menuitems {
	private String name;
	private double price;
	
	public Menuitems(String name, double price) {
		this.name = name;
		this.price = price;
	}
	
	public String getName() {
		return name;
	}
	
	public double getPrice() {
		return price;
	}
	
	public String toString() {
		return name + ": $" + price;
	}
}

class Dessert extends Menuitems {
	public Dessert(String name, double price) {
		super(name,price);
	}
	
	public String Special() {
		return "Sweet treat!";
	}
}

public class Inheritance {
	
	public static void main(String[] args) {
		Menuitems pizza = new Menuitems("Pizza", 123.90);
		Dessert iceCream = new Dessert("Ice cream", 56.90);
		
		System.out.println(pizza);
		System.out.println(iceCream);
	}

}

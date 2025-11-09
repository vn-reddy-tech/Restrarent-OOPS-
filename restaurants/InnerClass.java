package restaurants;
class Restaurants {
	private String name;
	
	public Restaurants(String name) {
		this.name = name;
	}
	
	public String getName() {
		return name;
	}
	
	class Kitchen {
		private int chef;
		
		public Kitchen(int chef) {
			this.chef = chef;
		}
		public int getChef() {
			return chef;
		}
		
		public void show() {
			System.out.println(chef + " Chefs are active in " + Restaurants.this.name);
		}
	}
}

public class InnerClass {
	public static void main(String[] args) {
		Restaurants r = new Restaurants("BMR");
				Restaurants.Kitchen k = r.new Kitchen(3);
		k.show();
	}
	

}

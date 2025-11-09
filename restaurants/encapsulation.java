package restaurants;

class Customer{
	private String name;
	private String phone;
	
	public Customer(String name, String phone) {
		this.name = name;
		SetPhone(phone);
	}
	
	public String getName() {
		return name;
	}
	
	public String getPhone() {
		return phone;
	}
	
	public void SetPhone(String phone) {
		if(phone != null && phone.matches("\\d{10}")) {
			this.phone = phone;
		}
	}
	
	public String toString() {
		return name + "(" + phone + ")";
	}
}



public class encapsulation {
   public static void main(String[] args) {
	   Customer c1 = new Customer("venkat", "919191919");
	   Customer c2 = new Customer("narendra", "82928928");
	   
	   System.out.println("Customet 1: " + c1);
	   System.out.println("Customer 2: " + c2);
}
}

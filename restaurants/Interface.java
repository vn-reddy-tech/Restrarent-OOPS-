package restaurants;

interface Payment{
	boolean pay(double amount);
}

class cashPayment implements Payment {
	public boolean pay(double amount) {
		System.out.println("Paid in cash: " + amount);
		return true;
	}
}

class cardPayment implements Payment {
	public boolean pay(double amount) {
		System.out.println("Paid in cash: " + amount);
		return true;
	}
}

public class Interface {
	
	public static void main(String[] args) {
		Payment cash =new  cashPayment();
		Payment card =new  cardPayment();
		
		cash.pay(2000.00);
		card.pay(898.00);
	}

}

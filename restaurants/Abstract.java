package restaurants;

abstract class Order {
   String CustomerName;
   double amount;
   
   Order(String CustomerName, double amount){
	   this.CustomerName = CustomerName;
	   this.amount = amount;
   }
   
   abstract void processOrder();
   
   void ShowSummary() {
	   System.out.println("Customet: " + CustomerName);
	   System.out.println("Amount: " + amount);
   }
}

  class DineInOrder extends Order {
	  DineInOrder(String customerName, double amount){
		  super(customerName, amount);
	  }
	  
	  void processOrder() {
		  System.out.println("Processing dine-in order....");
	  }
  }
  
  

public class Abstract {
	
	public static void main(String[] args) {
		Order o = new DineInOrder("narendra", 300);
		o.ShowSummary();
		o.processOrder();
	}

}



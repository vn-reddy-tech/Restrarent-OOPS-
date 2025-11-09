package restaurants;

class Bill {
   
    public double calculateBill(int quantity) {
        return quantity * 120.0; 
    }

    
    public double calculateBill(int quantity, boolean isTakeaway) {
        double baseAmount = quantity * 120.0;
        if (isTakeaway)
            return baseAmount + 20; 
        else
            return baseAmount; 
    }
}


class SpecialBill extends Bill {
    
    @Override
    public double calculateBill(int quantity) {
        return quantity * 180.0;
    }
}


class DiscountBill extends Bill {
   
    @Override
    public double calculateBill(int quantity) {
        double total = quantity * 120.0;
        return total * 0.9; 
    }
}


public class Polymorphism {
    public static void main(String[] args) {

      
        Bill normalBill = new Bill();

     
        Bill specialBill = new SpecialBill();
        Bill discountBill = new DiscountBill();

        System.out.println("Normal Bill: ₹" + normalBill.calculateBill(2));
        System.out.println("Takeaway Bill: ₹" + normalBill.calculateBill(2, true));

        System.out.println("Special Menu Bill: ₹" + specialBill.calculateBill(2));
        System.out.println("Discounted Bill: ₹" + discountBill.calculateBill(2));
    }
}


interface PaymentMethod{
    void pay(double amount);
}

class CreditCardPayment implements PaymentMethod{
    public void pay(double amount){
        System.out.println("Paid " + amount + " using Credit Card.");
    }
}

class PayPalPayment implements PaymentMethod{
    public void pay(double amount){
        System.out.println("Paid " + amount + " using PayPal.");
    }
}

class CryptocurrencyPayment implements PaymentMethod{
    public void pay(double amount){
        System.out.println("Paid " + amount + " using Cryptocurrency.");
    }
}

class PaymentStrategy {
   
    private PaymentMethod way;
   


    public PaymentStrategy(PaymentMethod way) {
        this.way = way;
       
    }

    public void checkout(double amount){
        way.pay(amount);

    }



}

public class MakePayment{

    public static void main(String[] args) {
        
        PaymentStrategy firstpay = new PaymentStrategy(new CreditCardPayment());
        firstpay.checkout(100.0);
    }
}
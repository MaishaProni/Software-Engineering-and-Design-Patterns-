package scratch.paymentbyFactory;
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

class PaymentFactory {
   
    public static PaymentMethod getPaymentMethod(String type) {
        type = type.toUpperCase();
        if (type.equals("CREDITCARD")) {
            return new CreditCardPayment();
        } else if (type.equals("PAYPAL")) {
            return new PayPalPayment();
        } else if (type.equals("CRYPTOCURRENCY")) {
            return new CryptocurrencyPayment();
        }
        throw new IllegalArgumentException("Unknown payment method: " + type);
    }



}

public class MakePayment{

    public static void main(String[] args) {
        
        PaymentMethod paymentMethod = PaymentFactory.getPaymentMethod("CreditCard");
        paymentMethod.pay(100.0);

        paymentMethod = PaymentFactory.getPaymentMethod("PayPal");
        paymentMethod.pay(200.0);

        paymentMethod = PaymentFactory.getPaymentMethod("Cryptocurrency");
        paymentMethod.pay(300.0);
    }
}
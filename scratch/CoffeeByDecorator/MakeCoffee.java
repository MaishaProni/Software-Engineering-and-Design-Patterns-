interface Coffee{
    String getDescription();
    double cost();
}

class PlainCoffee implements Coffee{

    public String getDescription(){
        return "Plain Coffee";
    }

    public double cost(){
        return 100.0;
    }
}

class AddMilk implements Coffee{
    
    private Coffee coffee;

    public AddMilk(Coffee coffee){
        this.coffee = coffee;
    }

    public String getDescription(){
        return coffee.getDescription() + ", Milk";
    }

    public double cost(){
        return coffee.cost() + 20.0;    }
}

class AddSugar implements Coffee{
    
    private Coffee coffee;

    public AddSugar(Coffee coffee){
        this.coffee = coffee;
    }

    public String getDescription(){
        return coffee.getDescription() + ", Sugar";
    }

    public double cost(){
        return coffee.cost() + 10.0;    }
}

class AddChocolate implements Coffee{
    
    private Coffee coffee;

    public AddChocolate(Coffee coffee){
        this.coffee = coffee;
    }

    public String getDescription(){
        return coffee.getDescription() + ", Chocolate";
    }

    public double cost(){
        return coffee.cost() + 30.0;    }
}


public class MakeCoffee{

    public static void main(String[] args) {
        
        Coffee coffee = new PlainCoffee();

        coffee = new AddChocolate(new AddSugar(new AddMilk(coffee)));
        System.out.println(coffee.getDescription() + " $" + coffee.cost());
    } 
}
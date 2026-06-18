//bad

// class Car {

//     private PetrolEngine engine =
//             new PetrolEngine();
// }

//good

interface Engine{
    void start();
}

class PetrolEngine implements Engine{

    public void start(){
        System.out.println("Petrol engine is starting...");
    }
}

class dieselEngine implements Engine{

    public void start(){
        System.out.println("Diesel engine is starting...");
    }
}

class car implements Engine{

    private Engine engine;
    public car(Engine engine){
        this.engine = engine;
    }

    public void start(){
        this.engine.start();
    }
}

public class dip {

    public static void main(String[] args) {
        Engine petrolEngine = new PetrolEngine();
        car petrolCar = new car(petrolEngine);
        petrolCar.start();

        Engine dieselEngine = new dieselEngine();
        car dieselCar = new car(dieselEngine);
        dieselCar.start();
     }
}
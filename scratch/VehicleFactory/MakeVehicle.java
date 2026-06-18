interface vehicle{
    void start();
    void stop();
}

class car implements vehicle{

    public void start(){
        System.out.println("Car is starting...");
    }

    public void stop(){
        System.out.println("Car is stopping...");
    }
}

class bike implements vehicle{

    public void start(){
        System.out.println("Bike is starting...");
    }

    public void stop(){
        System.out.println("Bike is stopping...");
    }
}

class Truck implements vehicle{

    public void start(){
        System.out.println("Truck is starting...");
    }

    public void stop(){
        System.out.println("Truck is stopping...");

    }

}

class VehicleFactory{

    public static vehicle createVehicle(String type){
        
        switch(type.toLowerCase()){
            case "car":
                return new car();
            case "bike":
                return new bike();
            case "truck":
                return new Truck();
            default:
                throw new IllegalArgumentException("Unknown vehicle type: " + type);
        }

    }
}

public class MakeVehicle{

    public static void main(String[] args) {
        
        vehicle myCar = VehicleFactory.createVehicle("car");
        myCar.start();
        myCar.stop();

        vehicle myBike = VehicleFactory.createVehicle("bike");
        myBike.start();
        myBike.stop();

        vehicle myTruck = VehicleFactory.createVehicle("truck");
        myTruck.start();
        myTruck.stop();
    }
}
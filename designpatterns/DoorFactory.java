

public class DoorFactory {

    public static IDoor makeDoor(int height, int width) {
        return new WoodenDoor(height, width);
    }
    
}

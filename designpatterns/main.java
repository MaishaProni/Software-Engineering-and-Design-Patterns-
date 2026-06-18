
public class main {

    public static void main(String[] args){
        IDoor door= DoorFactory.makeDoor(80, 120);
        System.out.println("Door height: " + door.getHeight());
    }
    
}

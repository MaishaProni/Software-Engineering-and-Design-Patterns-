

public class main {
    public static void main(String[] args) {
        Hunter hunter = new Hunter();
        
        ILion africanLion = new AfricanLion();
        ILion asiaLion = new AsiaLion();
        WildDog wildDog = new WildDog();
        
        
        ILion wildDogAdapter = new WildDogAdapter(wildDog);
        
        hunter.hunt(africanLion);
        hunter.hunt(asiaLion);
        hunter.hunt(wildDogAdapter);
    }
}

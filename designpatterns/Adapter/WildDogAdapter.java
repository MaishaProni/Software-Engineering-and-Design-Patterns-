

public class WildDogAdapter implements ILion {
    private WildDog wildDog;

    public WildDogAdapter(WildDog wildDog) {
        this.wildDog = wildDog;
    }

    public void roar(){
        wildDog.bark();
    }
}

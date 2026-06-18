

public class main {
    public static void main(String[] args) {
        Sheep original= new Sheep("Dolly","Mountain Sheep");
        Sheep cloned= original.clone();
        cloned.setName("Molly");
        System.out.println("Original sheep name: " + original.getName() + ", category: " + original.getCategory());
        System.out.println("Cloned sheep name: " + cloned.getName() + ", category: " + cloned.getCategory());
    }
}

// bad
// class Bird {
//     void fly(){}
// }

// class Penguin extends Bird {

//     void fly(){
//         throw new RuntimeException();
//     }
// }

// good

interface Flyable {
    void fly();
}

class Bird{}

class Sparrow extends Bird implements Flyable {

    public void fly(){
        System.out.println("Sparrow is flying...");
    }
}

class Penguin extends Bird {
    // Penguins can't fly, so we don't implement Flyable
}

public class lsp {

    public static void main(String[] args) {
        Sparrow sparrow = new Sparrow();
        sparrow.fly(); // Works fine

        Penguin penguin = new Penguin();
        // penguin.fly(); // This would cause a compile-time error, which is good
     }
}
//  bad
// class AreaCalculator {

//     double calculate(String shape){

//         if(shape.equals("circle"))
//             return 10;

//         if(shape.equals("rectangle"))
//             return 20;

//         return 0;
//     }
// }

// good
interface Shape{
    double area();
}

class circle implements Shape{

    public double area(){
        return 10;
    }
}

class rectangle implements Shape{

    public double area(){
        return 20;
    }
}

class AreaCalculator {

    double calculate(Shape shape){
        return shape.area();
    }
}

public class ocp{

    public static void main(String[] args) {
        AreaCalculator calculator = new AreaCalculator();

        Shape circle = new circle();
        System.out.println("Area of Circle: " + calculator.calculate(circle));

        Shape rectangle = new rectangle();
        System.out.println("Area of Rectangle: " + calculator.calculate(rectangle));
    }
}
// if we have a new shape , we can just add another class without 
// modifying the AreaCalculator class, thus adhering to the 
// Open/Closed Principle.
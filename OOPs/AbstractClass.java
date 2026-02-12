package OOPs;

public class AbstractClass {
    public static void main(String[] args) {
        Horse h = new Horse();
        h.eat();
        h.walk();
        System.out.println(h.color); // gives brown --> by default color given to all animals

        Chicken c = new Chicken();
        c.eat();
        c.walk();
    }
}

abstract class Animal {
    String color;

    // constructor
    Animal() {
        color = "brown"; // this color will be set bydefault for all the animals
    }

    void eat() {
        System.out.println("animal eats");
    }

    // abstract method
    abstract void walk(); // it is abstract method because we have not written its implementation
}

class Horse extends Animal {
    void changeColor() {
        color = "dark brown";
    }
    void walk() {
        System.out.println("walks on 4 legs");
    }
}

class Chicken extends Animal {
    void changeColor() {
        color = "yellow";
    }
    void walk() {
        System.out.println("walks on 2 leg");
    }
}
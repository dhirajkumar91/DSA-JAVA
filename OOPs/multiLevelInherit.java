package OOPs;

public class multiLevelInherit {
    public static void main(String[] args) {
        Dog dobby = new Dog();
        dobby.eat();
        dobby.legs = 4;
        System.out.println(dobby.legs);
    }
}

// Base Class
class Animal {
    String color;

    void eat() {
        System.out.println("eats");
    }

    void breathe() {
        System.out.println("breathes");
    }
}

// Derived Class or subclass
class Mammal extends Animal {
    int legs;
}

class Dog extends Mammal {
    String breed;
}

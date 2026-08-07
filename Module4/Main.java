package Module4;

public class Main {
    public static void main(String[] args) {
        Animal a = new Animal();
        Dog d = new Dog();
        GermanShephered g = new GermanShephered();

        Animal a1 = new Dog();
        Animal a2 = new GermanShephered();

        a1.eating();
        a2.eating();

        a.eating();

        d.bark();
        d.eating();

        g.eating();
        g.guard();
    }
}

class Animal {
    public void eating() {
        System.out.println("Eating...");
    }
}

class Dog extends Animal {
    public void bark() {
        System.out.println("Dog barking...");
    }
}

class GermanShephered extends Dog {
    public void guard() {
        System.out.println("Guarding...");
    }
}
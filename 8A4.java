// Base interface Animal
interface Animal {
    void eat();
}

// Interface Pet extends Animal
interface Pet extends Animal {
    void play();
}

// Class Dog implements Pet
class Dog implements Pet {
    private String name;

    Dog(String name) {
        this.name = name;
    }

    // Implement eat() from Animal
    @Override
    public void eat() {
        System.out.println(name + " is eating.");
    }

    // Implement play() from Pet
    @Override
    public void play() {
        System.out.println(name + " is playing.");
    }
}

// Test class
public class TestPet {
    public static void main(String[] args) {
        Dog myDog = new Dog("Buddy");

        myDog.eat();   // Calls eat() from Animal
        myDog.play();  // Calls play() from Pet
    }
}

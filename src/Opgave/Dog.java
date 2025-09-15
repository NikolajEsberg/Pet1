package Opgave;

//Subklasse: dog
public class Dog extends Pet {

    public Dog(String name) {
        super(name);
    }


    @Override
    public String makeSound() {
        return "Woof";
    }

    @Override
    public String toString() {
        return "Dog: " + name + "Says: " + makeSound();
    }
}

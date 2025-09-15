package Opgave;

public class Lizard extends Pet {

    public Lizard(String name) {
        super(name);
    }

    @Override
    public String makeSound() {
        return "SSSSssssSSSS";
    }

    @Override
    public String toString() {
        return "Lizard: " + name + "Says: " + makeSound();
    }
}
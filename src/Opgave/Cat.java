package Opgave;

//Subklasse: Cat
public class Cat extends Pet {

    public Cat(String name) {
        super(name);
    }


    @Override
    public String makeSound() {
        return "Meow";
    }

    @Override
    public String toString() {
        return "Cat: " + name + "Says: " + makeSound();
    }
}

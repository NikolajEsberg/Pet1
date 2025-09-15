package Opgave;

import java.util.Scanner;

//Superklasse: Pet
public class Pet {
    protected String name;

    public Pet (String name) {
        this.name = name;
    }

    public String makeSound() {
        return "Pet sound";
    }
    @Override
    public String toString() {
        return "Pet: " + name;
    }
}

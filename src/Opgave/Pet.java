package Homework.Lesson10;

import java.util.Scanner;

//Superklasse: Pet
class Pet {
    protected String name;

    public Pet (String name) {
        this.name = name;
    }

    public String makeSound(){
        return "Pet sound";
    }
    @Override
    public String toString() {
        return "Pet: " + name;
    }
}
        //Subklasse: dog
        class dog extends Pet {
            public dog (String name)
        super(name);
        }

        @Override
        public String makeSound() {
            return "Meow"
        }

        @Override
        public String toString() {
            return "Cat: " + name + "Says: " + makeSound:
        }

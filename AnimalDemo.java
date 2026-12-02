package com.mycompany.mavenproject2;
abstract class Animal {
    private String name;

    public Animal(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public abstract String makeSound();
}
class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }
    @Override
    public String makeSound() {
        return "Bark";
    }
}
class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }
    @Override
    public String makeSound() {
        return "Meow";
    }
}
public class AnimalDemo {
    public static void main(String[] args) {
        Animal dog = new Dog("Bruno");
        Animal cat = new Cat("Luna");

        System.out.println(dog.getName() + ": " + dog.makeSound());
        System.out.println(cat.getName() + ": " + cat.makeSound());
    }
}


package app;

import Animals.Animal;
import Animals.Dog;
import Animals.Cat;

public class Main {
    public static void main(String[] args) {

        Animal[] animals = {
            new Animal("Персик", 60),
            new Dog("Рекс", 80),
            new Cat("Луна")
        };

        for (Animal \animal : animals) {
            animal.printInfo();
            animal.makeSound();

            int games = 0;

            while (animal.play()) {
                games++;
            }

            animal.feed(25);
            animal.rest();

            System.out.println("Количество игр: " + games);
            animal.printInfo();
            System.out.println("...............");
        }

        Animal test = new Animal("Оскар", 90);
        test.feed(30);
        System.out.println("Энергия: " + test.getEnergy());

        test.feed(-20);
        test.feed(0);
        System.out.println("Энергия: " + test.getEnergy());

        Dog dog = new Dog("Бим", 20);

        System.out.println(dog.play());
        System.out.println(dog.getEnergy());
        System.out.println(dog.play());

        Dog dog1 = new Dog("Ричи", 50);
        Dog dog2 = new Dog("Бруно", 50);

        dog1.feed(30);

        System.out.println(dog1.getEnergy());
        System.out.println(dog2.getEnergy());
    }
}
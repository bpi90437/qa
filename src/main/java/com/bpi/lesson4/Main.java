package com.bpi.lesson4;

import com.bpi.lesson4.animals.Animal;
import com.bpi.lesson4.animals.Dog;
import com.bpi.lesson4.animals.Cat;
import com.bpi.lesson4.animals.Bowl;
import com.bpi.lesson4.figures.Shape;
import com.bpi.lesson4.figures.Circle;
import com.bpi.lesson4.figures.Rectangle;
import com.bpi.lesson4.figures.Triangle;

public class Main {

    public static void main(String[] args) {

        Dog dog = new Dog("Бобик");
        Cat cat = new Cat("Барсик");

        dog.run(150);
        dog.run(600);
        dog.swim(5);
        dog.swim(15);

        cat.run(150);
        cat.run(250);
        cat.swim(5);

        System.out.println();

        Bowl bowl = new Bowl(10);

        Cat[] cats = {
                new Cat("Мурка"),
                new Cat("Васька"),
                new Cat("Пушок")
        };

        for (Cat currentCat : cats) {
            currentCat.eat(bowl, 5);
        }

        System.out.println();

        for (Cat currentCat : cats) {
            System.out.println(currentCat.getName() + ": "
                    + (currentCat.isFull() ? "сыт" : "голоден"));
        }

        System.out.println("Осталось еды: " + bowl.getFood());

        bowl.addFood(15);
        System.out.println("После пополнения миски: " + bowl.getFood());

        System.out.println();

        System.out.println("Всего животных: " + Animal.getAnimalCount());
        System.out.println("Собак: " + Dog.getDogCount());
        System.out.println("Котов: " + Cat.getCatCount());

        System.out.println("\n========== ГЕОМЕТРИЧЕСКИЕ ФИГУРЫ ==========\n");

        Shape circle = new Circle(5, "Красный", "Черный");
        Shape rectangle = new Rectangle(4, 6, "Синий", "Белый");
        Shape triangle = new Triangle(3, 4, 5, "Зеленый", "Черный");

        circle.printInfo();
        rectangle.printInfo();
        triangle.printInfo();
    }
}

package com.bpi.lesson4.animals;

public class Cat extends Animal {

    private static int catCount = 0;
    private boolean full;

    public Cat(String name) {
        super(name, 200, 0);
        this.full = false;
        catCount++;
    }

    public boolean isFull() {
        return full;
    }

    public void eat(Bowl bowl, int amount) {
        if (bowl.decreaseFood(amount)) {
            full = true;
            System.out.println(name + " покушал.");
        } else {
            System.out.println(name + " не стал кушать. Недостаточно еды.");
        }
    }

    public static int getCatCount() {
        return catCount;
    }
}

package org.example;

public class Cat extends Animal{
    private boolean hasLongNails;

    public Cat(String name, int age, boolean isClean, boolean hasLongNails) {
        super(name, age, isClean);
        this.hasLongNails = hasLongNails;
    }

    public boolean isHasLongNails() {
        return hasLongNails;
    }

    public void setHasLongNails(boolean hasLongNails) {
        this.hasLongNails = hasLongNails;
    }

    @Override
    public void treatAnimal() {
        super.treatAnimal();
        this.hasLongNails = false;
    }
}
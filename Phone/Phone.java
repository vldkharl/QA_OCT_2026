package org.prog.Phone;

public class Phone {

    String model;
    String color;

    public Phone(String model, String color) {
        this.model = model;
        this.color = color;
    }

    public String toString() {
        return "Phone{model=" + model + ", color=" + color + "}";
    }
}
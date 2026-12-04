package org.prog.Phone;

import java.util.HashMap;
import java.util.Map;

public class Phone {

    String model;
    String color;

    HashMap<String, String> contacts = new HashMap<>();

    public Phone(String model, String color, String name, String number) {
        this.model = model;
        this.color = color;
        addContact(name, number);
    }

    public void addContact(String name, String number) {
        contacts.put(name, number);
    }

    public String getNumberByName(String name) {
        return contacts.get(name);
    }

    public String getNameByNumber(String number) {
        for (Map.Entry<String, String> contact : contacts.entrySet()) {
            if (contact.getValue().equals(number)) {
                return contact.getKey();
            }
        }
        return null;
    }

    public String toString() {
        return "Phone{model=" + model + ", color=" + color + ", contacts=" + contacts + "}";
    }
}
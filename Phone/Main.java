package org.prog.Phone;

import java.util.ArrayList;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        String[] colors = {"blue", "red", "white", "black", "green"};
        Random random = new Random();

        ArrayList<Phone> phones = new ArrayList<>();

        phones.add(new Phone("Iphone 11", colors[random.nextInt(5)]));
        phones.add(new Phone("Iphone 12", colors[random.nextInt(5)]));
        phones.add(new Phone("Iphone 13", colors[random.nextInt(5)]));
        phones.add(new Phone("Iphone 14", colors[random.nextInt(5)]));
        phones.add(new Phone("Bobofon 15", colors[random.nextInt(5)]));
        phones.add(new Phone("Samsung 21", colors[random.nextInt(5)]));
        phones.add(new Phone("Samsung 22", colors[random.nextInt(5)]));
        phones.add(new Phone("Bobofon 8", colors[random.nextInt(5)]));
        phones.add(new Phone("Xiaomi 13", colors[random.nextInt(5)]));
        phones.add(new Phone("OnePlus 11", colors[random.nextInt(5)]));

        for (Phone phone : phones) {
            if (phone.model == null || phone.color == null) {
                throw new MyPhoneException("У телефона нет модели или цвета");
            }
            System.out.println(phone);
        }
    }
}
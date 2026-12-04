package org.prog.session10;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Random;
import java.util.stream.Stream;

public class MyTest2 {

    @BeforeAll
    public static void beforeAll() {
        System.out.println("Runs once before all tests 2");
    }

    @BeforeEach
    public void beforeTest() {
        System.out.println("something happens before each test");
    }

    @Test
    public void test_1() {
        int i = randomInt();
        System.out.println("Checking that i is > 3");
        System.out.println("i is : " + i);
        Assertions.assertTrue(i > 3, "i is greater than 3");
        Assertions.assertFalse(i == 7, " we dont want i to be 7 for no reason at all");
    }

    @Test
    public void test_2() {
        System.out.println("My 2nd test");
    }

    @Test
    public void test_3() {
        System.out.println("My 3th test");
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3})
    public void test_4(int i) {
        System.out.println("param i : " + i);
        Assertions.assertFalse(i == 3, " i must not be 3");
    }

    @ParameterizedTest
    @MethodSource("testData")
    public void test_5(int i, int j) {
        System.out.println("param i : " + i);
        System.out.println("param j : " + j);
    }

    public static Stream<Arguments> testData() {
        //TODO: <------ any data generation
        return Stream.of(
                Arguments.of(randomInt(), randomInt()),
                Arguments.of(randomInt(), randomInt()),
                Arguments.of(randomInt(), randomInt())
        );
    }

    private static int randomInt() {
        Random random = new Random();
        return random.nextInt(100);
    }

}

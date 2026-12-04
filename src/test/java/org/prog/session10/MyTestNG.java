package org.prog.session10;

import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

public class MyTestNG {

    @BeforeSuite
    public void beforeAll() {
        System.out.println("This run before all tests");
    }

    @DataProvider
    public Object[][] dataSource(){
        return new Object[][]{
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9},
                {10, 11, 12}
        };
    }

    @Test(dataProvider = "dataSource")
    public void test_1(int i, int j, int k) {
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(i < 10, "I should be under 10");
        softAssert.assertTrue(j < 10, "J should be under 10");
        softAssert.assertTrue(k < 10, "K should be under 10");
        softAssert.assertAll();
    }

    @Test
    public void test_2() {
        System.out.println("My test ng test 2");
    }

    @Test
    public void test_3() {
        System.out.println("My test ng test 3");
    }
}

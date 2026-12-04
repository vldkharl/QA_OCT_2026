package org.prog.session10;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class MyTestNG2 {

    @DataProvider
    public Object[][] dataSource() {
        return new Object[][]{
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9},
                {10, 11, 12}
        };
    }

    @Test(dataProvider = "dataSource")
    public void test_1(int i, int j, int k) {
        if (i == 4) {
            throw new RuntimeException("i was 4 therefore exception!");
        }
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

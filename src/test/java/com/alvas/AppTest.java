package com.alvas;

import junit.framework.TestCase;

/**
 * Unit test for App.
 */
public class AppTest extends TestCase {

    public void testAdd() {
        App app = new App();
        int result = app.add(2, 3);

        System.out.println("Running test: 2 + 3 = " + result);

        assertEquals(5, result);
    }
}
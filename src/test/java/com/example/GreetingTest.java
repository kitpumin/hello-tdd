package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GreetingTest {

    @Test
    void testHelloFailsIntentionally() {
        Greeting greeting = new Greeting();
        String actual = greeting.sayHello("JUnit");
        // This test is designed to fail by providing an incorrect expected value.
        assertEquals("Hi, JUnit", actual);
    }

    @Test
    void testHelloNull() {
        Greeting greeting = new Greeting();
        String result = greeting.sayHello(null);
        // This test is designed to fail. The current implementation returns "Hello, Friend".
        assertEquals("This will fail", result);
    }
}
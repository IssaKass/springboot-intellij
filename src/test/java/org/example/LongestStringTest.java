package org.example;

import org.junit.jupiter.api.*;

/**
 * Author: abdallah-issakass
 */
class LongestStringTest {

    private LongestString underTest;

    @BeforeEach
    void setUp() {
        System.out.println("setup...");
        underTest = new LongestString();
    }

    @AfterEach
    void tearDown() {
        System.out.println("tear down...");
    }

    @BeforeAll
    static void beforeAll() {
        System.out.println("before all...");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("after all");
    }

    @Test
    void find() {
        // given
        String[] strings = {
                "Denis Idris",
                "Raul Bui",
                "Henry Qin",
                "Francisco Moussa"
        };

        // when
        String actual = underTest.find(strings);

        // then
        Assertions.assertEquals("Francisco Moussa", actual);
    }

    @Test
    void willNotFindWhenInputIsEmpty() {
        // given
        String arr[] = {};

        // when
        String actual = underTest.find(arr);

        // then
        Assertions.assertNull(actual);
    }
}
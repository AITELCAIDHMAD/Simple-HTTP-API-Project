package com.http.api.hello_api.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class HelloServiceTest {

    private HelloService helloService;

    @BeforeEach
    void setUp() {
        helloService = new HelloService();
    }

    @DisplayName("Valid names starting with A-M should return formatted name")
    @ParameterizedTest
    @ValueSource(strings = {"alice", "Alice", "ALICE", "bob", "Bob", "mary", "Mary", "mike", "Mike"})
    void testValidNamesFirstHalfAlphabet(String name) {
        String result = helloService.validateAndFormatName(name);
        assertNotNull(result);
        assertTrue(Character.isUpperCase(result.charAt(0)));
    }

    @Test
    @DisplayName("Name 'alice' should return 'Alice'")
    void testAliceFormattedCorrectly() {
        String result = helloService.validateAndFormatName("alice");
        assertEquals("Alice", result);
    }

    @Test
    @DisplayName("Name 'john' should return 'John'")
    void testJohnFormattedCorrectly() {
        String result = helloService.validateAndFormatName("john");
        assertEquals("John", result);
    }

    @Test
    @DisplayName("Name starting with 'a' should be valid")
    void testNameStartingWithA() {
        assertDoesNotThrow(() -> helloService.validateAndFormatName("a"));
    }

    @Test
    @DisplayName("Name starting with 'm' should be valid")
    void testNameStartingWithM() {
        assertDoesNotThrow(() -> helloService.validateAndFormatName("mary"));
    }

    @DisplayName("Invalid names starting with N-Z should throw exception")
    @ParameterizedTest
    @ValueSource(strings = {"nancy", "Nancy", "NANCY", "olivia", "Olivia", "peter", "Peter", "zoe", "Zoe"})
    void testInvalidNamesSecondHalfAlphabet(String name) {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> helloService.validateAndFormatName(name)
        );
        assertEquals("Invalid Input", exception.getMessage());
    }

    @Test
    @DisplayName("Name starting with 'n' should throw exception")
    void testNameStartingWithN() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> helloService.validateAndFormatName("nancy")
        );
        assertEquals("Invalid Input", exception.getMessage());
    }

    @Test
    @DisplayName("Name starting with 'z' should throw exception")
    void testNameStartingWithZ() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> helloService.validateAndFormatName("zoe")
        );
        assertEquals("Invalid Input", exception.getMessage());
    }

    @Test
    @DisplayName("Null name should throw exception")
    void testNullName() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> helloService.validateAndFormatName(null)
        );
        assertEquals("Name parameter is required", exception.getMessage());
    }

    @Test
    @DisplayName("Empty string should throw exception")
    void testEmptyName() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> helloService.validateAndFormatName("")
        );
        assertEquals("Name parameter is required", exception.getMessage());
    }

    @Test
    @DisplayName("Whitespace-only string should throw exception")
    void testWhitespaceOnlyName() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> helloService.validateAndFormatName("   ")
        );
        assertEquals("Name parameter is required", exception.getMessage());
    }

    @Test
    @DisplayName("Name with leading/trailing spaces should be trimmed")
    void testNameWithSpaces() {
        String result = helloService.validateAndFormatName("  alice  ");
        assertEquals("Alice", result);
    }

    @Test
    @DisplayName("Name starting with number should throw exception")
    void testNameStartingWithNumber() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> helloService.validateAndFormatName("123alice")
        );
        assertEquals("Name must start with a letter", exception.getMessage());
    }

    @Test
    @DisplayName("Name starting with special character should throw exception")
    void testNameStartingWithSpecialCharacter() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> helloService.validateAndFormatName("@alice")
        );
        assertEquals("Name must start with a letter", exception.getMessage());
    }

    @Test
    @DisplayName("Single character 'a' should be valid")
    void testSingleCharacterA() {
        String result = helloService.validateAndFormatName("a");
        assertEquals("A", result);
    }

    @Test
    @DisplayName("Single character 'm' should be valid")
    void testSingleCharacterM() {
        String result = helloService.validateAndFormatName("m");
        assertEquals("M", result);
    }

    @Test
    @DisplayName("Single character 'n' should throw exception")
    void testSingleCharacterN() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> helloService.validateAndFormatName("n")
        );
        assertEquals("Invalid Input", exception.getMessage());
    }
}

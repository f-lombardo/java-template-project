package it.francolombardo.prova.application;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @org.junit.jupiter.api.Test
    void getWelcomeMessage() {
        assertEquals("Hello world!", Main.getWelcomeMessage());
    }
}
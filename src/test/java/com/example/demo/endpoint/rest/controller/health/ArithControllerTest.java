package com.example.demo.endpoint.rest.controller.health;
 import com.example.demo.service.ArithService;
import org.junit.jupiter.api.Test;

class ArithControllerTest {
    private final ArithService arithService = new ArithService();

    @Test
    void add() {
        var a = 5;
        var b = 10 ;

        var sum = arithService.add(a, b);
    }

    @Test
    void soustract() {
        var a = 5;
        var b = 10 ;

        var sum = arithService.soustract(a, b);
    }

    @Test
    void multiply() {
        var a = 5;
        var b = 10 ;

        var sum = arithService.multiply(a, b);
    }

    @Test
    void divide() {
        var a = 5;
        var b = 10 ;

        var sum = arithService.divide(a, b);
    }
}
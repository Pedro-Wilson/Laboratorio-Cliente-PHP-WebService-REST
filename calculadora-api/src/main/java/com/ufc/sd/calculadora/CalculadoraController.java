package com.ufc.sd.calculadora;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CalculadoraController {

    // Endpoint: /somar/{num1}/{num2}
    // Ex: http://localhost:8080/somar/10/5
    @GetMapping("/somar/{num1}/{num2}")
    public double somar(@PathVariable double num1, @PathVariable double num2) {
        return num1 + num2;
    }

    // Endpoint: /subtrair/{num1}/{num2}
    @GetMapping("/subtrair/{num1}/{num2}")
    public double subtrair(@PathVariable double num1, @PathVariable double num2) {
        return num1 - num2;
    }

    // Endpoint: /multiplicar/{num1}/{num2}
    @GetMapping("/multiplicar/{num1}/{num2}")
    public double multiplicar(@PathVariable double num1, @PathVariable double num2) {
        return num1 * num2;
    }

    // Endpoint: /dividir/{num1}/{num2}
    @GetMapping("/dividir/{num1}/{num2}")
    public double dividir(@PathVariable double num1, @PathVariable double num2) {
        if (num2 == 0) {
            // Retorna um erro ou Double.NaN, mas para simplicidade retorna 0
            return 0; 
        }
        return num1 / num2;
    }
}
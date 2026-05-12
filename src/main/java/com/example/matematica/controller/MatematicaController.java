package com.example.matematica.controller;

import com.example.matematica.service.MatematicaService;
import org.springframework.web.bind.annotation.*;

@RestController
public class MatematicaController {

    private MatematicaService matematicaService;

    public MatematicaController(MatematicaService matematicaService) {
        this.matematicaService = matematicaService;
    }

    @GetMapping("/adicionar-get")
    public double adicionarGet(@RequestParam double parcela1, @RequestParam double parcela2) {
        return matematicaService.adicionar(parcela1, parcela2);
    }

    @GetMapping("/subtrair-get")
    public double subtrairGet(@RequestParam double minuendo, @RequestParam double subtraendo) {
        return matematicaService.subtrair(minuendo, subtraendo);
    }

    @GetMapping("/multiplicar-get")
    public double multiplicarGet(@RequestParam double multiplicando, @RequestParam double multiplicador) {
        return matematicaService.multiplicar(multiplicando, multiplicador);
    }

    @GetMapping("/dividir-get")
    public double dividirGet(@RequestParam double dividendo, @RequestParam double divisor) {
        return matematicaService.dividir(dividendo, divisor);
    }

    @GetMapping("/exponenciar-get")
    public double exponenciarGet(@RequestParam double base, @RequestParam double expoente) {
        return matematicaService.dividir(base, expoente);
    }

    @PostMapping("/adicionar-post")
    public double adicionarPost(@RequestParam double parcela1, @RequestParam double parcela2) {
        return matematicaService.adicionar(parcela1, parcela2);
    }

    @PostMapping("/subtrair-post")
    public double subtrairPost(@RequestParam double minuendo, @RequestParam double subtraendo) {
        return matematicaService.subtrair(minuendo, subtraendo);
    }

    @PostMapping("/multiplicar-post")
    public double multiplicarPost(@RequestParam double multiplicando, @RequestParam double multiplicador) {
        return matematicaService.multiplicar(multiplicando, multiplicador);
    }

    @PostMapping("/dividir-post")
    public double dividirPost(@RequestParam double dividendo, @RequestParam double divisor) {
        return matematicaService.dividir(dividendo, divisor);
    }

    @PostMapping("/exponenciar-post")
    public double exponenciarPost(@RequestParam double base, @RequestParam double expoente) {
        return matematicaService.dividir(base, expoente);
    }

}

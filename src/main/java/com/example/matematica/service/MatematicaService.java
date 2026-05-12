package com.example.matematica.service;

import org.springframework.stereotype.Service;

@Service
public class MatematicaService {

    public double adicionar(double parcela1, double parcela2) {
        return parcela1 + parcela2;
    }

    public double subtrair(double minuendo, double subtraendo) {
        return minuendo - subtraendo;
    }

    public double multiplicar(double multiplicando, double multiplicador) {
        return multiplicando * multiplicador;
    }

    public double dividir(double dividendo, double divisor) {
        return dividendo / divisor;
    }

    public double exponenciar(double base, double expoente) {
        return Math.pow(base, expoente);
    }

}

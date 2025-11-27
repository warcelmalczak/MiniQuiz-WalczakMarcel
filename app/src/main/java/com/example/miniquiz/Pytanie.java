package com.example.miniquiz;

public class Pytanie {
    String tresc;
    String odpA;
    String odpB;
    String odpC;
    String poprawna;

    public Pytanie(String tresc, String odpA, String odpB, String odpC, String poprawna) {
        this.tresc = tresc;
        this.odpA = odpA;
        this.odpB = odpB;
        this.odpC = odpC;
        this.poprawna = poprawna;
    }
}

package dev.hasantarik.day_05_Integrant_Arithmetic;

/*
Ön Arttırma: ++ operatörü — ++a — Değişkenin değerini önce 1 artırır, ardından artmış olan yeni değeri o satırdaki işleme sokar.

Son Arttırma: ++ operatörü — a++ — Değişkenin mevcut değerini önce o satırdaki işleme sokar, işlem bittikten sonra değerini 1 artırır.

Çıkarma (Azaltma): -- operatörü — --a — Değişkenin değerini önce 1 azaltır, ardından azalmış olan yeni değeri o satırdaki işleme sokar.

Son Çıkarma (Azaltma): -- operatörü — a-- — Değişkenin mevcut değerini önce o satırdaki işleme sokar, işlem bittikten sonra değerini 1 azaltır.

 */

public class aritmetic_operators_2 {
    static void main (String[]args){

        int B =5;

        IO.print(B);
        IO.print(B++);
        IO.print(B);

        IO.print(++B);
        IO.print(--B);
        IO.print(B--);
        IO.print(B);

    }
}

package hu.szamalk.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FeladatokTest {
    Szavak szavak;

  /*  @BeforeAll
    static void feltolt(){
        szavak = new ArrayList<>();
        //beolvasás, teszt adattal feltölés
    }*/

    @BeforeEach
    void setUp() {
        szavak = new Szavak();
        szavak.setSzavak("Indul a görög a a aludni.");
    }

    @Test
    void szavakSzama() {
    }

    @Test
    void leghosszabbSzoIndexe() {
        Assertions.assertEquals(5, szavak.getLeghosszabbSzo());
    }

    @Test
    void betukSzama() {
        Assertions.assertEquals(25, szavak.getMennyiBetu());
    }

    @Test
    void csere() {
        szavak.doCsere(5);
        Assertions.assertEquals(".ludnia", szavak.getSzavak()[5]);
    }

    @Test
    void egyformaSzavak() {
        Assertions.assertEquals(true, szavak.getVanEgyformaSzo());
    }

    @Test
    void betuStatisztika() {
    }
}
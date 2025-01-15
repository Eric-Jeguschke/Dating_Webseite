package com.example.test.NutzerProfil;

import com.example.demo.LogIn.LogIn;
import com.example.demo.NutzerProfil.NutzerProfil;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

public class NutzerProfilTest {
    private int nutzerID = 0;

    private String vorname = "Fillip";
    private String nachName = "Neugibauer";

    private int nutzerAlter = 20;

    private String geschlecht = "männlich";
    private String wohnort = "lübeck";


    @Test
    void testNutzerProfilCreate() {
        LogIn login = Mockito.mock(LogIn.class);

        NutzerProfil nutzerProfil = NutzerProfil.nutzerProfil(
                vorname, nachName, nutzerAlter, geschlecht, wohnort, login);

        assertEquals(nutzerID, nutzerProfil.getNutzerID());
        assertEquals(vorname, nutzerProfil.getVorname());
        assertEquals(nachName, nutzerProfil.getNachName());
        assertEquals(nutzerAlter, nutzerProfil.getNutzerAlter());
        assertEquals(geschlecht, nutzerProfil.getGeschlecht());
        assertEquals(wohnort, nutzerProfil.getWohnort());
        assertSame(login, nutzerProfil.geteMail());
    }

    @Test
    void testToString() {
        NutzerProfil nutzerProfil = new NutzerProfil();
        LogIn mockedLogin = Mockito.mock(LogIn.class);

        nutzerProfil.setNutzerID(nutzerID);
        nutzerProfil.setVorname(vorname);
        nutzerProfil.setNachName(nachName);
        nutzerProfil.setNutzerAlter(nutzerAlter);
        nutzerProfil.setGeschlecht(geschlecht);
        nutzerProfil.setWohnort(wohnort);
        nutzerProfil.seteMail(mockedLogin);


        String result = "ID: " + nutzerID + " \n" +
                "Vorname: " + vorname + " \n" +
                "Name: " + nachName + " \n" +
                "Alter: " + nutzerAlter + " \n" +
                "Geschlecht: " + geschlecht + " \n" +
                "Wohnort: " + wohnort + " \n" +
                "eMail: " + mockedLogin + " \n ";

        assertEquals(nutzerProfil.toString(), result);
    }
}

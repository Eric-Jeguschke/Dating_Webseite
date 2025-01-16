package com.example.test.Match;

import com.example.demo.Chat.Chat;
import com.example.demo.Match.Match;
import com.example.demo.NutzerProfil.NutzerProfil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import org.mockito.Mockito;

class MatchTest {
    private int nutzerID1 = 0;
    private int nutzerID2 = 1;
    private int bildStatus = 0;

    @Test
    void testMatchCreation() {
        Chat mockedChat = Mockito.mock(Chat.class);
        NutzerProfil mockedNutzerProfil1 = Mockito.mock(NutzerProfil.class);
        NutzerProfil mockedNutzerProfil2 = Mockito.mock(NutzerProfil.class);


        Match match = Match.match(nutzerID1, nutzerID2, bildStatus, mockedChat);

        assertEquals(nutzerID1, match.getNutzerID1());
        assertEquals(nutzerID2, match.getNutzerID2());
        assertEquals(bildStatus, match.getBildenthuellungsStatus());
        assertSame(mockedChat, match.getChat());
    }

    @Test
    void testToString() {
        Chat mockedChat = Mockito.mock(Chat.class);
        Match match = new Match();
        match.setNutzerID1(nutzerID1);
        match.setNutzerID2(nutzerID2);
        match.setBildenthuellungsStatus(bildStatus);
        match.setChat(mockedChat);

        String result = "ID: " + 0 + " \n" +
                "NutzerID1: " + nutzerID1 + " \n" +
                "NutzerID2: " + nutzerID2 + " \n" +
                "Bildenthüllungsstatus: " + bildStatus + " \n" +
                "chat: " + mockedChat + " \n";

        assertEquals(result, match.toString());
    }
}
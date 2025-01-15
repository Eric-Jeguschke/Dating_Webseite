package com.example.demo.Match;

import com.example.demo.Chat.Chat;
import com.example.demo.Match;
import com.example.demo.NutzerProfil.NutzerProfil;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.mockito.Mockito;

class MatchTest {

    @Test
    void testMatchCreation() {
        // Arrange
        Chat mockChat = Mockito.mock(Chat.class);
        NutzerProfil mockNutzerProfil1 = Mockito.mock(NutzerProfil.class);
        NutzerProfil mockNutzerProfil2 = Mockito.mock(NutzerProfil.class);

        int nutzerID1 = 1;
        int nutzerID2 = 2;
        int bildenthuehlungsStatus = 0;

        // Act
        Match match = Match.match(nutzerID1, nutzerID2, bildenthuehlungsStatus, mockChat);

        // Assert
        assertEquals(nutzerID1, match.getNutzerID1());
        assertEquals(nutzerID2, match.getNutzerID2());
        assertEquals(bildenthuehlungsStatus, match.getBildenthüllungsStatus());
        assertSame(mockChat, match.getChat());
    }

    @Test
    void testToString() {
        Chat mockChat = Mockito.mock(Chat.class);

        Match match = new Match();
        match.setNutzerID1(1);
        match.setNutzerID2(2);
        match.setBildenthüllungsStatus(0);
        match.setChat(mockChat);

        String expectedString = "ID: 0 \n" +
                "NutzerID1: 1 \n" +
                "NutzerID2: 2 \n" +
                "Bildenthüllungsstatus: 0 \n" +
                "chat: null \n";

        assertEquals(expectedString, match.toString());
    }
}
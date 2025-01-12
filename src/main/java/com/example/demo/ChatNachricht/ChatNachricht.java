package com.example.demo.ChatNachricht;

import com.example.demo.Nachricht.Nachricht;
import jakarta.persistence.*;

import java.util.Date;


@Entity
@Table(name = "chatNachrichten")
public class ChatNachricht {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int chatNachrichtID;

    private String text;

    public ChatNachricht() {}

    public void setText(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    @Override
    public String toString() {
        return String.format("ID: %s \n" +
                "Text: %s \n", chatNachrichtID, text);
    }

    public String showInChat() {
        return String.format("%s", text);
    }

    public static ChatNachricht chatNachricht(String text) {
        ChatNachricht chatNachricht = new ChatNachricht();
        chatNachricht.setText(text);
        return chatNachricht;
    }
}

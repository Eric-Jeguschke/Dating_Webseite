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

    @OneToOne
    private Nachricht nachricht;

    public ChatNachricht() {}

    public void setText(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public Nachricht getNachricht() {
        return nachricht;
    }

    public void setNachricht(Nachricht nachricht) {
        this.nachricht = nachricht;
    }


    @Override
    public String toString() {
        return String.format("ID: %s \n" +
                "Text: %s \n" +
                "Nachricht: %s \n", chatNachrichtID, text, nachricht);
    }

    public String showInChat() {
        return String.format("%s", text);
    }

    public ChatNachricht chatNachricht(String text, Nachricht nachricht) {
        ChatNachricht chatNachricht = new ChatNachricht();
        chatNachricht.setNachricht(nachricht);
        chatNachricht.setText(text);
        return chatNachricht;
    }
}

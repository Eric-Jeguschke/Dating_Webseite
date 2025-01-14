package com.example.demo.Nachricht;

// Autor: Paul Kretzschmar

public class NachrichtMinimal {

    private int sender;
    private String message;
    private String time;
    private int chatId;


    public NachrichtMinimal(int sender, String message, String time, int chatId) {
        this.sender = sender;
        this.message = message;
        this.time = time;
        this.chatId = chatId;
    }

    public static NachrichtMinimal fromNachricht(Nachricht nachricht, int chatId) {
        return new NachrichtMinimal(nachricht.getSender(), nachricht.show(),
                String.format("%s %s", nachricht.getDatum(), nachricht.getZeitstempel()), chatId);
    }

    public int getSender() {
        return sender;
    }

    public String getMessage() {
        return message;
    }

    public String getTime() {
        return time;
    }

    public int getChatId() {
        return chatId;
    }

    public void setSender(int sender) {
        this.sender = sender;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public void setChatId(int chatId) {
        this.chatId = chatId;
    }
}
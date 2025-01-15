package com.example.demo.Chat;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ChatTest{
    public Boolean testGetterMethod(){
        Chat chat = new Chat();
        return chat.getChatID() == (int) chat.getChatID();
    }


}
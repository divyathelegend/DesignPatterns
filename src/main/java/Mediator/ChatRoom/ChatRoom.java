package Mediator.ChatRoom;

import java.util.ArrayList;
import java.util.List;

public class ChatRoom implements Mediator{

    List<User> users = new ArrayList<>();

    @Override
    public void sendMessage(String message, User fromUser) {
        for(User toUsers : users) {
            // if the user is not the sender, send the message
            if(toUsers != fromUser) {
                toUsers.receive(message);
            }
        }
    }

    @Override
    public void addUser(User user) {
        users.add(user);
    }
}

package Mediator.ChatRoom;

public class User {

    public String userName;
    private Mediator mediator;

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void send(String message){
        System.out.println("Sending message");
        mediator.sendMessage(message, this);
    }

    public void receive(String message){
        System.out.println(this.userName + " received: " + message);
    }

}

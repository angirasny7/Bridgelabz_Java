
package DesignPattern;

import java.util.ArrayList;
import java.util.List;

/*
 * Pattern 17: Mediator Pattern
 * Allows users to communicate through a central ChatRoom mediator.
 */

public class MediatorPatternDemo {

    // Mediator interface
    interface ChatMediator {
        void sendMessage(String message, User sender);
        void addUser(User user);
    }

    // Concrete mediator
    static class ChatRoom implements ChatMediator {

        private List<User> users = new ArrayList<>();

        // Add users to the chat room
        @Override
        public void addUser(User user) {
            users.add(user);
        }

        // Send message to all users except sender
        @Override
        public void sendMessage(String message, User sender) {

            for (User user : users) {

                if (user != sender) {
                    user.receiveMessage(message, sender.getName());
                }
            }
        }
    }

    // User class
    static class User {

        private String name;
        private ChatMediator mediator;

        public User(String name, ChatMediator mediator) {
            this.name = name;
            this.mediator = mediator;
        }

        public String getName() {
            return name;
        }

        // Send message through mediator
        public void sendMessage(String message) {

            System.out.println(name + " sends: " + message);
            mediator.sendMessage(message, this);
        }

        // Receive message from another user
        public void receiveMessage(String message, String senderName) {

            System.out.println(
                    name + " received from " + senderName + ": " + message
            );
        }
    }

    // Main method
    public static void main(String[] args) {

        // Create chat room
        ChatMediator chatRoom = new ChatRoom();

        // Create users
        User user1 = new User("Rahul", chatRoom);
        User user2 = new User("Priya", chatRoom);
        User user3 = new User("Aman", chatRoom);

        // Add users to chat room
        chatRoom.addUser(user1);
        chatRoom.addUser(user2);
        chatRoom.addUser(user3);

        // Send messages
        user1.sendMessage("Hello everyone!");

        System.out.println();

        user2.sendMessage("Hi Rahul!");
    }
}

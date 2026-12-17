
import java.util.*;

// Custom Exception: User already exists
class UserAlreadyExistsException extends Exception {
    UserAlreadyExistsException(String message) {
        super(message);
    }
}

// Custom Exception: User not found
class UserNotFoundException extends Exception {
    UserNotFoundException(String message) {
        super(message);
    }
}

// Message Class
class Message {
    String sender;
    String message;

    Message(String sender, String message) {
        this.sender = sender;
        this.message = message;
    }
}

// User Class
class User {
    String name;
    Queue<Message> inbox;

    User(String name) {
        this.name = name;
        inbox = new ArrayDeque<>();
    }
}

// Messaging Application
public class main {

    static HashMap<String, User> users = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    // 1. Create User
    static void createUser() throws UserAlreadyExistsException {

        System.out.print("Enter username: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Username cannot be empty!");
            return;
        }

        if (users.containsKey(name)) {
            throw new UserAlreadyExistsException(
                "User already exists!"
            );
        }

        User user = new User(name);
        users.put(name, user);

        System.out.println("User created successfully!");
    }

    // 2. Send Message
    static void sendMessage() throws UserNotFoundException {

        System.out.print("Enter sender name: ");
        String sender = sc.nextLine().trim();

        if (!users.containsKey(sender)) {
            throw new UserNotFoundException(
                "Sender does not exist!"
            );
        }

        System.out.print("Enter receiver name: ");
        String receiver = sc.nextLine().trim();

        if (!users.containsKey(receiver)) {
            throw new UserNotFoundException(
                "Receiver does not exist!"
            );
        }

        System.out.print("Enter your message: ");
        String msg = sc.nextLine();

        Message message = new Message(sender, msg);

        users.get(receiver).inbox.add(message);

        System.out.println("Message sent successfully!");
    }

    // 3. Display Messages
    static void displayMessages() {

        System.out.print("Enter username: ");
        String username = sc.nextLine().trim();

        User user = users.get(username);

        if (user == null) {
            System.out.println("User not found!");
            return;
        }

        if (user.inbox.isEmpty()) {
            System.out.println("Inbox is empty!");
            return;
        }

        System.out.println("\n===== " + username + "'s INBOX =====");

        // Store messages according to sender
        LinkedHashMap<String, ArrayList<String>> messagesBySender =
                new LinkedHashMap<>();

        // Group messages
        for (Message msg : user.inbox) {

            messagesBySender
                .computeIfAbsent(msg.sender, k -> new ArrayList<>())
                .add(msg.message);
        }

        // Display grouped messages
        for (Map.Entry<String, ArrayList<String>> entry :
                messagesBySender.entrySet()) {

            System.out.println("From: " + entry.getKey());

            for (String msg : entry.getValue()) {
                System.out.println("Message: " + msg);
            }

            System.out.println("----------------------");
        }
    }

    // Main Method
    public static void main(String[] args) {

        int choice = 0;

        do {

            try {

                System.out.println("\n===== MESSAGING APPLICATION =====");
                System.out.println("1. Create User");
                System.out.println("2. Send Message");
                System.out.println("3. Display Messages");
                System.out.println("4. Exit");

                System.out.print("Enter Choice: ");

                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        createUser();
                        break;

                    case 2:
                        sendMessage();
                        break;

                    case 3:
                        displayMessages();
                        break;

                    case 4:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (UserAlreadyExistsException |
                     UserNotFoundException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (InputMismatchException e) {

                System.out.println("Please enter valid input!");
                sc.nextLine();
            }

        } while (choice != 4);

        sc.close();

        
    }
}

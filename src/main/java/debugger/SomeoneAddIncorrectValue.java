package debugger;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class SomeoneAddIncorrectValue {

    public static void main(String[] args) {
        // ...

        aLotOfCodeThatAddsMessagesToQueue();

        // ...

        for (Message message : queue) {
            process(message);
        }
    }

    private static void aLotOfCodeThatAddsMessagesToQueue() {
        addToQueue(message1);

        for (Message message : messages) {
            addToQueue(message);
        }

        addToQueue(message4);

        addToQueue(message3);
    }

    private static void addToQueue(Message message) {
        queue.add(message);
    }

    private static void process(Message message) {
        if (message == null) {
            throw new NullPointerException("message is null");
        }
    }

    private static Message message1 = new Message("Item 1");
    private static Message message2 = new Message("Item 2");
    private static Message message3 = new Message("Item 3");
    private static Message message4 = null;

    private static List<Message> queue = new ArrayList<>();

    private static List<Message> messages = Stream.of(
            "Item 11", "Item 12", "Item 13", "Item 14", "Item 15", "Item 16")
            .map(Message::new)
            .toList();


    private record Message(String text) {
    }

}

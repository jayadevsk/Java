
import java.util.Arrays;

public class Expansion {

    // Grow the event queue
    public static Event[] growQueue(
            Event[] current, int newCapacity) {

        if (newCapacity < current.length) {
            throw new IllegalArgumentException(
                "New capacity cannot be smaller");
        }

        return Arrays.copyOf(current, newCapacity);
    }

    // Simple Event class
    static class Event {
        String name;

        Event(String name) {
            this.name = name;
        }

        public String toString() {
            return name;
        }
    }

    public static void main(String[] args) {

        Event[] current = {
            new Event("Event A"),
            new Event("Event B"),
            new Event("Event C")
        };

        Event[] result = growQueue(current, 5);

        System.out.println(Arrays.toString(result));
    }
}

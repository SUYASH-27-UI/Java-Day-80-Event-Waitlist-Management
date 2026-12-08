
import java.util.*;
import java.util.Locale;

public class Main {

    static final int CAPACITY = 3;

    static LinkedHashMap<String, String> attendees =
        new LinkedHashMap<>();

    static Queue<String> waitlist = new ArrayDeque<>();

    static HashSet<String> registeredNames = new HashSet<>();

    static String normalize(String name) {
        return name.trim().toLowerCase(Locale.ROOT);
    }

    static void registerParticipant(Scanner sc) {
        System.out.print("Enter participant name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        String key = normalize(name);

        if (registeredNames.contains(key)) {
            System.out.println("Participant already registered!");
            return;
        }

        registeredNames.add(key);

        if (attendees.size() < CAPACITY) {
            attendees.put(key, name);
            System.out.println("Registration confirmed!");
        } else {
            waitlist.add(name);
            System.out.println("Event full! Added to waitlist.");
        }
    }

    static void cancelRegistration(Scanner sc) {
        System.out.print("Enter participant name: ");
        String name = sc.nextLine().trim();

        String key = normalize(name);

        if (attendees.containsKey(key)) {
            attendees.remove(key);
            registeredNames.remove(key);

            System.out.println("Registration cancelled!");

            if (!waitlist.isEmpty()) {
                String promoted = waitlist.poll();
                attendees.put(normalize(promoted), promoted);

                System.out.println(
                    promoted + " promoted from waitlist!"
                );
            }

        } else if (waitlist.removeIf(
            person -> person.equalsIgnoreCase(name)
        )) {
            registeredNames.remove(key);
            System.out.println("Waitlist registration cancelled!");

        } else {
            System.out.println("Participant not found!");
        }
    }

    static void viewAttendees() {
        System.out.println("\n===== CONFIRMED PARTICIPANTS =====");

        if (attendees.isEmpty()) {
            System.out.println("No confirmed participants.");
        } else {
            for (String name : attendees.values()) {
                System.out.println(name);
            }
        }

        System.out.println(
            "Available Seats: " + (CAPACITY - attendees.size())
        );
    }

    static void viewWaitlist() {
        System.out.println("\n===== WAITLIST =====");

        if (waitlist.isEmpty()) {
            System.out.println("Waitlist is empty.");
            return;
        }

        int position = 1;

        for (String name : waitlist) {
            System.out.println(position + ". " + name);
            position++;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== EVENT MANAGEMENT =====");
            System.out.println("1. Register Participant");
            System.out.println("2. Cancel Registration");
            System.out.println("3. View Participants");
            System.out.println("4. View Waitlist");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");

            String input = sc.nextLine();

            int choice;

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid menu number!");
                continue;
            }

            switch (choice) {
                case 1:
                    registerParticipant(sc);
                    break;

                case 2:
                    cancelRegistration(sc);
                    break;

                case 3:
                    viewAttendees();
                    break;

                case 4:
                    viewWaitlist();
                    break;

                case 5:
                    System.out.println("Exiting Event Management...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

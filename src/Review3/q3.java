package Review3;


//not attempted
import java.util.*;

class Station {

    int stationId;
    String stationName;
    int distanceFromSource;

    Station next;

    // Constructor
    Station(int stationId, String stationName, int distanceFromSource) {

        this.stationId = stationId;
        this.stationName = stationName;
        this.distanceFromSource = distanceFromSource;

        this.next = null;
    }
}

class TrainRoute {

    Station head;

    // Add station at beginning
    void addAtBeginning(int id, String name, int distance) {

        Station newStation = new Station(id, name, distance);

        newStation.next = head;

        head = newStation;

        System.out.println("Station added at beginning.");
    }

    // Add station at end
    void addAtEnd(int id, String name, int distance) {

        Station newStation = new Station(id, name, distance);

        if (head == null) {

            head = newStation;

            System.out.println("Station added.");
            return;
        }

        Station current = head;

        while (current.next != null) {

            current = current.next;
        }

        current.next = newStation;

        System.out.println("Station added at end.");
    }

    // Insert station after a given station
    void insertBetween(String previousStation, int id, String name, int distance) {

        Station current = head;

        while (current != null &&
                !current.stationName.equalsIgnoreCase(previousStation)) {

            current = current.next;
        }

        if (current == null) {

            System.out.println("Previous station not found.");
            return;
        }

        Station newStation = new Station(id, name, distance);

        newStation.next = current.next;

        current.next = newStation;

        System.out.println("Station inserted successfully.");
    }

    // Remove station
    void removeStation(String stationName) {

        if (head == null) {

            System.out.println("Route is empty.");
            return;
        }

        // Remove first station
        if (head.stationName.equalsIgnoreCase(stationName)) {

            head = head.next;

            System.out.println("Station removed.");
            return;
        }

        Station current = head;

        while (current.next != null &&
                !current.next.stationName.equalsIgnoreCase(stationName)) {

            current = current.next;
        }

        if (current.next == null) {

            System.out.println("Station not found.");
            return;
        }

        current.next = current.next.next;

        System.out.println("Station removed successfully.");
    }

    // Display complete route
    void displayRoute() {

        if (head == null) {

            System.out.println("No stations in route.");
            return;
        }

        Station current = head;

        System.out.println("\nTrain Route:");

        while (current != null) {

            System.out.println(
                    current.stationId + " - " +
                            current.stationName + " - " +
                            current.distanceFromSource + " km"
            );

            current = current.next;
        }
    }

    // Find total distance
    void totalDistance() {

        int total = 0;

        Station current = head;

        while (current != null) {

            total += current.distanceFromSource;

            current = current.next;
        }

        System.out.println("Total Route Distance: " + total + " km");
    }

    // Search station
    void searchStation(String stationName) {

        Station current = head;

        while (current != null) {

            if (current.stationName.equalsIgnoreCase(stationName)) {

                System.out.println("Station Found!");

                System.out.println("ID: " + current.stationId);
                System.out.println("Name: " + current.stationName);
                System.out.println("Distance: " + current.distanceFromSource);

                return;
            }

            current = current.next;
        }

        System.out.println("Station not found.");
    }
}

public class q3{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TrainRoute route = new TrainRoute();

        while (true) {

            System.out.println("\n===== TRAIN ROUTE NAVIGATION SYSTEM =====");

            System.out.println("1. Add Station at Beginning");
            System.out.println("2. Add Station at End");
            System.out.println("3. Insert Station Between");
            System.out.println("4. Remove Station");
            System.out.println("5. Display Route");
            System.out.println("6. Find Total Distance");
            System.out.println("7. Search Station");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    sc.nextLine();

                    System.out.print("Enter Station ID: ");
                    int id1 = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Station Name: ");
                    String name1 = sc.nextLine();

                    System.out.print("Enter Distance: ");
                    int distance1 = sc.nextInt();

                    route.addAtBeginning(id1, name1, distance1);

                    break;

                case 2:

                    sc.nextLine();

                    System.out.print("Enter Station ID: ");
                    int id2 = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Station Name: ");
                    String name2 = sc.nextLine();

                    System.out.print("Enter Distance: ");
                    int distance2 = sc.nextInt();

                    route.addAtEnd(id2, name2, distance2);

                    break;

                case 3:

                    sc.nextLine();

                    System.out.print("Enter Previous Station Name: ");
                    String prev = sc.nextLine();

                    System.out.print("Enter New Station ID: ");
                    int id3 = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter New Station Name: ");
                    String name3 = sc.nextLine();

                    System.out.print("Enter Distance: ");
                    int distance3 = sc.nextInt();

                    route.insertBetween(prev, id3, name3, distance3);

                    break;

                case 4:

                    sc.nextLine();

                    System.out.print("Enter Station Name to Remove: ");
                    String removeName = sc.nextLine();

                    route.removeStation(removeName);

                    break;

                case 5:

                    route.displayRoute();

                    break;

                case 6:

                    route.totalDistance();

                    break;

                case 7:

                    sc.nextLine();

                    System.out.print("Enter Station Name to Search: ");
                    String search = sc.nextLine();

                    route.searchStation(search);

                    break;

                case 8:

                    System.out.println("Program Ended.");

                    System.exit(0);

                default:

                    System.out.println("Invalid choice.");
            }
        }
    }
}

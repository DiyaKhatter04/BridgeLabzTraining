package Review3;

import java.util.*;

//confused in logic of waiting list calculation and revenue generating

class Airline {

    String name;
    int number;
    int seats;
    int revenue;

    Airline(String name, int number, int seats) {

        this.name = name;
        this.number = number;
        this.seats = seats;
        this.revenue = 0;
    }

    void display() {

        System.out.println("Flight Name: " + name);
        System.out.println("Flight Number: " + number);
        System.out.println("Available Seats: " + seats);
        System.out.println("Revenue: " + revenue);
        System.out.println("----------------------");
    }
}

class q2 {

    public static void main(String[] args) {

        ArrayList<Airline> list = new ArrayList<>();

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n1: ADD FLIGHT");
            System.out.println("2: BOOK TICKET");
            System.out.println("3: CANCEL TICKET");
            System.out.println("4: DISPLAY FLIGHTS");
            System.out.println("5: CALCULATE REVENUE");
            System.out.println("6: EXIT");

            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    sc.nextLine();

                    System.out.print("Enter flight name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter flight number: ");
                    int number = sc.nextInt();

                    System.out.print("Enter number of seats: ");
                    int seats = sc.nextInt();

                    list.add(new Airline(name, number, seats));

                    System.out.println("Flight Added Successfully!");

                    break;

                case 2:

                    System.out.print("Enter flight number: ");
                    int bookNumber = sc.nextInt();

                    System.out.print("Enter seats to book: ");
                    int seatsBooked = sc.nextInt();

                    boolean booked = false;

                    for (Airline a : list) {

                        if (a.number == bookNumber) {

                            if (a.seats >= seatsBooked) {

                                a.seats -= seatsBooked;

                                a.revenue += seatsBooked * 5000;

                                System.out.println("Ticket Booked!");

                            } else {

                                System.out.println("Seats Not Available!");
                            }

                            booked = true;
                        }
                    }

                    if (!booked) {

                        System.out.println("Flight Not Found!");
                    }

                    break;

                case 3:

                    System.out.print("Enter flight number: ");
                    int cancelNumber = sc.nextInt();

                    System.out.print("Enter seats to cancel: ");
                    int cancelSeats = sc.nextInt();

                    boolean cancelled = false;

                    for (Airline a : list) {

                        if (a.number == cancelNumber) {

                            a.seats += cancelSeats;

                            a.revenue -= cancelSeats * 5000;

                            System.out.println("Ticket Cancelled!");

                            cancelled = true;
                        }
                    }

                    if (!cancelled) {

                        System.out.println("Flight Not Found!");
                    }

                    break;

                case 4:

                    for (Airline a : list) {

                        a.display();
                    }

                    break;

                case 5:

                    int totalRevenue = 0;

                    for (Airline a : list) {

                        totalRevenue += a.revenue;
                    }

                    System.out.println("Total Revenue: " + totalRevenue);

                    break;

                case 6:

                    System.out.println("Program Ended.");

                    System.exit(0);

                default:

                    System.out.println("Invalid Choice!");
            }
        }
    }
}


//
//    void bookTicket(String passengerName) {
//
//        if (availableSeats > 0) {
//
//            passengers.add(passengerName);
//            availableSeats--;
//
//            revenue += ticketPrice;
//
//            System.out.println("Ticket Booked for " + passengerName);
//
//        } else {
//
//            waitingList.add(passengerName);
//
//            System.out.println("No seats available.");
//            System.out.println(passengerName + " added to waiting list.");
//        }
//    }
//
//    void cancelTicket(String passengerName) {
//
//        if (passengers.remove(passengerName)) {
//
//            availableSeats++;
//
//            revenue -= ticketPrice;
//
//            System.out.println("Ticket Cancelled.");
//
//            if (!waitingList.isEmpty()) {
//
//                String nextPassenger = waitingList.remove(0);
//
//                passengers.add(nextPassenger);
//
//                availableSeats--;
//
//                revenue += ticketPrice;
//
//                System.out.println(nextPassenger + " moved from waiting list.");
//            }
//
//        } else {
//
//            System.out.println("Passenger not found.");
//        }
//    }
//}
//
//public class Main {
//
//    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//
//        ArrayList<Flight> flights = new ArrayList<>();
//
//        while (true) {
//
//            System.out.println("\n1. Add Flight");
//            System.out.println("2. Book Ticket");
//            System.out.println("3. Cancel Ticket");
//            System.out.println("4. Show Flights");
//            System.out.println("5. Exit");
//
//            System.out.print("Enter choice: ");
//            int choice = sc.nextInt();
//
//            switch (choice) {
//
//                case 1:
//
//                    System.out.print("Enter Flight ID: ");
//                    int id = sc.nextInt();
//
//                    sc.nextLine();
//
//                    System.out.print("Enter Flight Name: ");
//                    String name = sc.nextLine();
//
//                    System.out.print("Enter Total Seats: ");
//                    int seats = sc.nextInt();
//
//                    System.out.print("Enter Ticket Price: ");
//                    double price = sc.nextDouble();
//
//                    flights.add(new Flight(id, name, seats, price));
//
//                    System.out.println("Flight Added.");
//                    break;
//
//                case 2:
//
//                    System.out.print("Enter Flight ID: ");
//                    int bookId = sc.nextInt();
//
//                    sc.nextLine();
//
//                    System.out.print("Enter Passenger Name: ");
//                    String passenger = sc.nextLine();
//
//                    for (Flight f : flights) {
//
//                        if (f.flightId == bookId) {
//
//                            f.bookTicket(passenger);
//                        }
//                    }
//
//                    break;
//
//                case 3:
//
//                    System.out.print("Enter Flight ID: ");
//                    int cancelId = sc.nextInt();
//
//                    sc.nextLine();
//
//                    System.out.print("Enter Passenger Name: ");
//                    String cancelPassenger = sc.nextLine();
//
//                    for (Flight f : flights) {
//
//                        if (f.flightId == cancelId) {
//
//                            f.cancelTicket(cancelPassenger);
//                        }
//                    }
//
//                    break;
//
//                case 4:
//
//                    for (Flight f : flights) {
//
//                        f.display();
//                    }
//
//                    break;
//
//                case 5:
//
//                    System.out.println("Program Ended.");
//                    System.exit(0);
//
//                default:
//
//                    System.out.println("Invalid Choice.");
//            }
//        }
//    }
//}
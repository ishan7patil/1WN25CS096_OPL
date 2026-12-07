import java.util.LinkedList;
import java.util.Scanner;

public class BusRouteManagementSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LinkedList<String> stops = new LinkedList<>();

        int choice;
        String stop;
        int position;

        do {
            System.out.println("\n--- Bus Route Management System ---");
            System.out.println("1. Add stop at beginning");
            System.out.println("2. Add stop at end");
            System.out.println("3. Add stop at specified position");
            System.out.println("4. Remove stop by name");
            System.out.println("5. Remove stop by position");
            System.out.println("6. Search for a stop");
            System.out.println("7. Display all stops");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter bus stop name: ");
                    stop = sc.nextLine();
                    stops.addFirst(stop);
                    System.out.println("Stop added at beginning successfully.");
                    break;

                case 2:
                    System.out.print("Enter bus stop name: ");
                    stop = sc.nextLine();
                    stops.addLast(stop);
                    System.out.println("Stop added at end successfully.");
                    break;

                case 3:
                    System.out.print("Enter bus stop name: ");
                    stop = sc.nextLine();

                    System.out.print("Enter position: ");
                    position = sc.nextInt();

                    if (position >= 1 && position <= stops.size() + 1) {
                        stops.add(position - 1, stop);
                        System.out.println("Stop added successfully.");
                    } else {
                        System.out.println("Invalid position!");
                    }
                    break;

                case 4:
                    System.out.print("Enter stop name to remove: ");
                    stop = sc.nextLine();

                    if (stops.remove(stop)) {
                        System.out.println("Stop deleted successfully.");
                    } else {
                        System.out.println("Bus stop not found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter position to remove: ");
                    position = sc.nextInt();

                    if (position >= 1 && position <= stops.size()) {
                        stop = stops.remove(position - 1);
                        System.out.println(stop + " deleted successfully.");
                    } else {
                        System.out.println("Invalid position!");
                    }
                    break;

                case 6:
                    System.out.print("Enter stop name to search: ");
                    stop = sc.nextLine();

                    if (stops.contains(stop)) {
                        System.out.println("Bus stop found: " + stop);
                    } else {
                        System.out.println("Bus stop not found.");
                    }
                    break;

                case 7:
                    System.out.println("\nBus Route:");
                    if (stops.isEmpty()) {
                        System.out.println("No bus stops available.");
                    } else {
                        for (int i = 0; i < stops.size(); i++) {
                            System.out.println((i + 1) + ". " + stops.get(i));
                        }
                    }
                    break;

                case 8:
                    System.out.println("Exiting Bus Route Management System.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 8);

        sc.close();
        
        System.out.println("\nIshan L. Patil\n1WN25CS096");
    }
}

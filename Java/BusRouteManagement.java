import java.util.LinkedList;
import java.util.Scanner;

public class BusRouteManagement {
    public static void main(String[] args) {
        LinkedList<String> route = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        route.add("Banashankari");
        route.add("Jayanagar");
        route.add("Majestic");

        do {
            System.out.println("\n--- Bus Route Management System ---");
            System.out.println("1. Add stop at the beginning");
            System.out.println("2. Add stop at the end");
            System.out.println("3. Add stop at a specific position");
            System.out.println("4. Remove stop by name");
            System.out.println("5. Remove stop by position");
            System.out.println("6. Search for a bus stop");
            System.out.println("7. Display complete route");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 
            
            switch (choice) {
                case 1:
                    System.out.print("Enter bus stop name: ");
                    String firstStop = sc.nextLine();
                    route.addFirst(firstStop);
                    System.out.println("'" + firstStop + "' added at the beginning.");
                    break;

                case 2:
                    System.out.print("Enter bus stop name: ");
                    String lastStop = sc.nextLine();
                    route.addLast(lastStop);
                    System.out.println("'" + lastStop + "' added at the end.");
                    break;

                case 3:
                    System.out.print("Enter bus stop name: ");
                    String midStop = sc.nextLine();
                    System.out.print("Enter position (1 to " + (route.size() + 1) + "): ");
                    int addPos = sc.nextInt();
                    if (addPos >= 1 && addPos <= route.size() + 1) {
                        route.add(addPos - 1, midStop);
                        System.out.println("'" + midStop + "' added at position " + addPos + ".");
                    } else {
                        System.out.println("Invalid position!");
                    }
                    break;

                case 4:
                    System.out.print("Enter bus stop name to remove: ");
                    String remName = sc.nextLine();
                    if (route.remove(remName)) {
                        System.out.println("'" + remName + "' removed successfully.");
                    } else {
                        System.out.println("Bus stop '" + remName + "' not found.");
                    }
                    break;

                case 5:
                    if (route.isEmpty()) {
                        System.out.println("Route is empty.");
                        break;
                    }
                    System.out.print("Enter position to remove (1 to " + route.size() + "): ");
                    int remPos = sc.nextInt();
                    if (remPos >= 1 && remPos <= route.size()) {
                        String removed = route.remove(remPos - 1);
                        System.out.println("'" + removed + "' removed from position " + remPos + ".");
                    } else {
                        System.out.println("Invalid position!");
                    }
                    break;

                case 6:
                    System.out.print("Enter bus stop name to search: ");
                    String searchStop = sc.nextLine();
                    int index = route.indexOf(searchStop);
                    if (index != -1) {
                        System.out.println("'" + searchStop + "' found at stop #" + (index + 1) + ".");
                    } else {
                        System.out.println("Bus stop '" + searchStop + "' not found in the route.");
                    }
                    break;

                case 7:
                    if (route.isEmpty()) {
                        System.out.println("No bus stops in the route.");
                    } else {
                        System.out.println("Current Bus Route:");
                        for (int i = 0; i < route.size(); i++) {
                            System.out.print(route.get(i));
                            if (i < route.size() - 1) System.out.print(" -> ");
                        }
                        System.out.println();
                    }
                    break;

                case 8:
                    System.out.println("Exiting Bus Route Management System.");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 8);

        sc.close();
    }
}

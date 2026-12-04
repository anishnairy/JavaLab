class BusReservation {
    int seats = 1;
    
    void bookSeat(String name) {
        if (seats > 0) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            seats--;
            System.out.println(name + " booked the seat");
        } else {
            System.out.println(name + ": Seat unavailable");
        }
    }

    synchronized void syncBookSeat(String name) {
        bookSeat(name);
    }
}

class Customer extends Thread {
    BusReservation bus;
    String name;
    boolean sync;

    Customer(BusReservation bus, String name, boolean sync) {
        this.bus = bus;
        this.name = name;
        this.sync = sync;
    }

    public void run() {
        if (sync)
            bus.syncBookSeat(name);
        else
            bus.bookSeat(name);
    }
}

public class SyncReservation {
    public static void main(String[] args)
            throws InterruptedException {

        BusReservation b1 = new BusReservation();

        System.out.println("Without Synchronization:");

        Customer c1 = new Customer(b1, "Customer 1", false);
        Customer c2 = new Customer(b1, "Customer 2", false);

        c1.start();
        c2.start();

        c1.join();
        c2.join();

        BusReservation b2 = new BusReservation();

        System.out.println("\nWith Synchronization:");

        Customer c3 = new Customer(b2, "Customer 3", true);
        Customer c4 = new Customer(b2, "Customer 4", true);

        c3.start();
        c4.start();
    }
}
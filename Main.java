class BusReservation {
    boolean seatBooked = false;

    // Without synchronization
    void bookSeat(String customer) {
        if (!seatBooked) {
            System.out.println(customer + " is trying to book the seat");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            seatBooked = true;
            System.out.println(customer + " successfully booked the seat");
        } else {
            System.out.println(customer + " failed. Seat already booked");
        }
    }

    // With synchronization
    synchronized void bookSeatSync(String customer) {
        if (!seatBooked) {
            System.out.println(customer + " is trying to book the seat");

            seatBooked = true;
            System.out.println(customer + " successfully booked the seat");
        } else {
            System.out.println(customer + " failed. Seat already booked");
        }
    }
}

public class Main {
    public static void main(String[] args) throws InterruptedException {

        System.out.println("WITHOUT SYNCHRONIZATION");

        BusReservation bus1 = new BusReservation();

        Thread t1 = new Thread(() -> bus1.bookSeat("Customer 1"));
        Thread t2 = new Thread(() -> bus1.bookSeat("Customer 2"));

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("\nWITH SYNCHRONIZATION");

        BusReservation bus2 = new BusReservation();

        Thread t3 = new Thread(() -> bus2.bookSeatSync("Customer 1"));
        Thread t4 = new Thread(() -> bus2.bookSeatSync("Customer 2"));

        t3.start();
        t4.start();

        t3.join();
        t4.join();
        
        System.out.println("\nIshan L. Patil\n1WN25CS096");
    }
}

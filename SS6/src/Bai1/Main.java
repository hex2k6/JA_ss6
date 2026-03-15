package Bai1;

public class Main {

    public static void main(String[] args) {

        TicketPool roomA = new TicketPool("A");
        TicketPool roomB = new TicketPool("B");

        roomA.addTicket(new Ticket("A-001"));
        roomA.addTicket(new Ticket("A-002"));

        roomB.addTicket(new Ticket("B-001"));
        roomB.addTicket(new Ticket("B-002"));

        BookingCounter counter1 =
                new BookingCounter("Quầy 1", roomA, roomB, true);

        BookingCounter counter2 =
                new BookingCounter("Quầy 2", roomA, roomB, false);

        Thread t1 = new Thread(counter1);
        Thread t2 = new Thread(counter2);

        t1.start();
        t2.start();
    }
}
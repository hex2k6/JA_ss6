package Bai3;
public class Main {

    public static void main(String[] args) throws InterruptedException {

        TicketPool roomA = new TicketPool("A");
        TicketPool roomB = new TicketPool("B");

        roomA.addTickets(5);
        roomB.addTickets(5);

        BookingCounter counter1 =
                new BookingCounter("Quầy 1", roomA);

        BookingCounter counter2 =
                new BookingCounter("Quầy 2", roomB);

        TicketSupplier supplier =
                new TicketSupplier(roomA, roomB,
                        3, 3000, 3);

        Thread t1 = new Thread(counter1);
        Thread t2 = new Thread(counter2);
        Thread t3 = new Thread(supplier);

        t1.start();
        t2.start();
        t3.start();

        Thread.sleep(15000);

        t1.interrupt();
        t2.interrupt();

        System.out.println("\nKết thúc chương trình");

        System.out.println("Quầy 1 bán được: "
                + counter1.getSoldCount() + " vé");

        System.out.println("Quầy 2 bán được: "
                + counter2.getSoldCount() + " vé");

        System.out.println("Vé còn lại phòng A: "
                + roomA.getRemainingTickets());

        System.out.println("Vé còn lại phòng B: "
                + roomB.getRemainingTickets());
    }
}
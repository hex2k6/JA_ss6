package Bai1;

public class BookingCounter implements Runnable {

    private String name;
    private TicketPool roomA;
    private TicketPool roomB;
    private boolean lockAFirst;

    public BookingCounter(String name, TicketPool roomA, TicketPool roomB, boolean lockAFirst) {
        this.name = name;
        this.roomA = roomA;
        this.roomB = roomB;
        this.lockAFirst = lockAFirst;
    }

    public void sellCombo() {

        TicketPool first = lockAFirst ? roomA : roomB;
        TicketPool second = lockAFirst ? roomB : roomA;

        synchronized (first) {

            Ticket t1 = null;

            if (first.hasTicket()) {
                t1 = first.getTicket();
                System.out.println(name + ": Đã lấy vé " + t1.getId());
            }

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {}

            System.out.println(name + ": Đang chờ vé phòng " + second.getRoomName());

            synchronized (second) {

                Ticket t2 = null;

                if (second.hasTicket()) {
                    t2 = second.getTicket();
                }

                if (t1 != null && t2 != null) {
                    System.out.println(name + " bán combo thành công: "
                            + t1.getId() + " & " + t2.getId());
                } else {

                    if (t1 != null)
                        first.returnTicket(t1);

                    if (t2 != null)
                        second.returnTicket(t2);

                    System.out.println(name + ": Bán combo thất bại");
                }
            }
        }
    }

    @Override
    public void run() {
        while (true) {
            sellCombo();
        }
    }
}
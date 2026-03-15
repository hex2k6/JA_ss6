package Bai5;

import java.util.Random;

public class BookingCounter implements Runnable {

    private String counterName;
    private TicketPool[] pools;

    private Random random = new Random();

    public BookingCounter(String counterName, TicketPool[] pools) {
        this.counterName = counterName;
        this.pools = pools;
    }

    @Override
    public void run() {

        while (true) {

            TicketPool pool = pools[random.nextInt(pools.length)];

            boolean isVIP = random.nextBoolean();

            Ticket ticket = pool.holdTicket(isVIP, counterName);

            if (ticket != null) {

                try {

                    Thread.sleep(3000);

                } catch (InterruptedException e) {
                }

                pool.sellHeldTicket(ticket, counterName);
            }

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
            }
        }
    }
}
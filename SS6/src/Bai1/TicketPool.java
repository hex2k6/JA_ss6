package Bai1;

import java.util.LinkedList;
import java.util.Queue;

public class TicketPool {

    private String roomName;
    private Queue<Ticket> tickets = new LinkedList<>();

    public TicketPool(String roomName) {
        this.roomName = roomName;
    }

    public void addTicket(Ticket t) {
        tickets.add(t);
    }

    public Ticket getTicket() {
        return tickets.poll();
    }

    public void returnTicket(Ticket t) {
        tickets.add(t);
    }

    public boolean hasTicket() {
        return !tickets.isEmpty();
    }

    public String getRoomName() {
        return roomName;
    }
}
package tejal;

class TicketBooking {
    private int totalTickets = 10;

    public synchronized void bookTicket(String userName, int requestedTickets) {
        if (totalTickets >= requestedTickets) {
            System.out.println(userName + " is booking " + requestedTickets + " ticket(s).");
            try {
                Thread.sleep(1000); // simulate delay
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            totalTickets -= requestedTickets;
            System.out.println(userName + " booked " + requestedTickets + " ticket(s). Remaining tickets: " + totalTickets);
        } else {
            System.out.println(userName + " could not book ticket(s). Not enough tickets available.");
        }
    }
}

class UserThread extends Thread {
    private TicketBooking ticketBooking;
    private String userName;
    private int tickets;

    public UserThread(TicketBooking ticketBooking, String userName, int tickets) {
        this.ticketBooking = ticketBooking;
        this.userName = userName;
        this.tickets = tickets;
    }

    @Override
    public void run() {
        ticketBooking.bookTicket(userName, tickets);
    }
}

public class task15 {
    public static void main(String[] args) {
        TicketBooking ticketBooking = new TicketBooking();

        UserThread user1 = new UserThread(ticketBooking, "User1", 4);
        UserThread user2 = new UserThread(ticketBooking, "User2", 3);
        UserThread user3 = new UserThread(ticketBooking, "User3", 5);

        user1.start();
        user2.start();
        user3.start();
    }
}
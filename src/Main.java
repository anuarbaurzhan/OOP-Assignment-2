public class Main {

    public static void main(String[] args) {

        Customer customer = new Customer("Anuar", "anuar@gmail.com");

        ConcertTicket concertTicket = new ConcertTicket(
                "Summer Festival",
                15000,
                5,
                12,
                customer,
                "Imagine Dragons",
                1000
        );

        TrainTicket trainTicket = new TrainTicket(
                "Astana - Almaty",
                12000,
                3,
                8,
                customer,
                "075T",
                2000
        );

        VIPConcertTicket vipTicket = new VIPConcertTicket(
                "Rock Festival",
                20000,
                1,
                1,
                customer,
                "Linkin Park",
                1500,
                5000
        );

        System.out.println("===== CONCERT TICKET =====");
        System.out.println(concertTicket);
        System.out.println("Description: " + concertTicket.describe());
        System.out.println("Total price: " + concertTicket.calculatePrice());
        System.out.println(concertTicket.getConcertInfo());

        System.out.println("\n===== TRAIN TICKET =====");
        System.out.println(trainTicket);
        System.out.println("Description: " + trainTicket.describe());
        System.out.println("Total price: " + trainTicket.calculatePrice());
        System.out.println(trainTicket.getTrainInfo());

        System.out.println("\n===== VIP CONCERT TICKET =====");
        System.out.println(vipTicket);
        System.out.println("Total price: " + vipTicket.calculatePrice());
        System.out.println(vipTicket.getVIPInfo());

        System.out.println("\n===== COMPOSITION =====");
        System.out.println("Concert seat: " + concertTicket.getSeatInfo());
        System.out.println("Train seat: " + trainTicket.getSeatInfo());

        System.out.println("\n===== AGGREGATION =====");
        System.out.println("Customer before change: " + customer.getName());

        customer.setName("Anuar Baurzhan");

        System.out.println("Concert customer: " + concertTicket.getCustomerName());
        System.out.println("Train customer: " + trainTicket.getCustomerName());

        System.out.println("\n===== INHERITANCE =====");
        Ticket ticket = vipTicket;
        System.out.println(ticket.describe());
        System.out.println("Price through Ticket reference: " + ticket.calculatePrice());

        System.out.println("\n===== INVALID VALUE TEST =====");

        try {
            Customer invalidCustomer = new Customer("", "test@gmail.com");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid customer rejected: " + e.getMessage());
        }
    }
}
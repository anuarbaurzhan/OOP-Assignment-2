public class TicketTest {

    public static void main(String[] args) {

        int passed = 0;
        int failed = 0;

        Customer customer = new Customer("Anuar", "anuar@gmail.com");

        ConcertTicket concert = new ConcertTicket(
                "Summer Festival", 15000, 5, 12,
                customer, "Imagine Dragons", 1000
        );

        TrainTicket train = new TrainTicket(
                "Astana - Almaty", 12000, 3, 8,
                customer, "075T", 2000
        );

        VIPConcertTicket vip = new VIPConcertTicket(
                "Rock Festival", 20000, 1, 1,
                customer, "Linkin Park", 1500, 5000
        );

        // Test 1
        if (concert.calculatePrice() == 16000) {
            System.out.println("PASS: Concert price");
            passed++;
        } else {
            System.out.println("FAIL: Concert price");
            failed++;
        }

        // Test 2
        if (train.calculatePrice() == 14000) {
            System.out.println("PASS: Train price");
            passed++;
        } else {
            System.out.println("FAIL: Train price");
            failed++;
        }

        // Test 3
        if (vip.calculatePrice() == 26500) {
            System.out.println("PASS: VIP price");
            passed++;
        } else {
            System.out.println("FAIL: VIP price");
            failed++;
        }

        // Test 4
        if (concert.describe().contains("Imagine Dragons")) {
            System.out.println("PASS: Concert description");
            passed++;
        } else {
            System.out.println("FAIL: Concert description");
            failed++;
        }

        // Test 5
        if (train.describe().contains("075T")) {
            System.out.println("PASS: Train description");
            passed++;
        } else {
            System.out.println("FAIL: Train description");
            failed++;
        }

        // Test 6
        if (vip.getSeatInfo().contains("Row: 1")) {
            System.out.println("PASS: Inherited seat method");
            passed++;
        } else {
            System.out.println("FAIL: Inherited seat method");
            failed++;
        }

        // Test 7
        customer.setName("Anuar Baurzhan");

        if (concert.getCustomerName().equals("Anuar Baurzhan")
                && train.getCustomerName().equals("Anuar Baurzhan")) {
            System.out.println("PASS: Shared customer");
            passed++;
        } else {
            System.out.println("FAIL: Shared customer");
            failed++;
        }

        // Test 8
        ConcertTicket freeFeeConcert = new ConcertTicket(
                "Test Concert", 10000, 2, 4,
                customer, "Test Artist", 0
        );

        if (freeFeeConcert.calculatePrice() == 10000) {
            System.out.println("PASS: Zero service fee");
            passed++;
        } else {
            System.out.println("FAIL: Zero service fee");
            failed++;
        }

        // Test 9
        try {
            new ConcertTicket(
                    "Invalid Concert", -100, 2, 4,
                    customer, "Test Artist", 500
            );

            System.out.println("FAIL: Invalid price");
            failed++;

        } catch (IllegalArgumentException e) {
            System.out.println("PASS: Invalid price rejected");
            passed++;
        }

        // Test 10
        try {
            new Customer("", "test@gmail.com");

            System.out.println("FAIL: Invalid customer");
            failed++;

        } catch (IllegalArgumentException e) {
            System.out.println("PASS: Invalid customer rejected");
            passed++;
        }

        System.out.println("\n===== TEST RESULTS =====");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}
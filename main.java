package ArrayQueue;

public class main {
    public static void main(String[] args) {
        CircularArrayQueue<packet> buffer = new CircularArrayQueue<>();   // capacity 4

        // The seven sample packets: IDs P101 to P107 are generated automatically
        packet p101 = new packet("192.168.1.10", "192.168.1.20", "TCP");
        packet p102 = new packet("192.168.1.11", "192.168.1.21", "UDP");
        packet p103 = new packet("192.168.1.12", "10.0.0.5",     "ICMP");
        packet p104 = new packet("10.0.0.7",     "172.16.0.9",   "TCP");
        packet p105 = new packet("172.16.0.3",   "192.168.1.20", "UDP");
        packet p106 = new packet("192.168.1.30", "8.8.8.8",      "TCP");
        packet p107 = new packet("192.168.1.40", "192.168.1.1",  "ICMP");

        // ---------- STEP 1: Check new queue; dequeue ----------
        System.out.println("=== STEP 1: Check new queue; dequeue ===");
        System.out.println("  " + buffer.status());
        try {
            buffer.dequeue();
        } catch (EmptyQueueException e) {
            System.out.println("  dequeue() handled, no crash: " + e.getMessage());
        }

        // ---------- STEP 2: Enqueue P101-P104 ----------
        System.out.println("\n=== STEP 2: Enqueue P101-P104 ===");
        buffer.enqueue(p101);
        buffer.enqueue(p102);
        buffer.enqueue(p103);
        buffer.enqueue(p104);
        System.out.println("  " + buffer.status());

        // ---------- STEP 3: Dequeue twice ----------
        System.out.println("\n=== STEP 3: Dequeue twice ===");
        System.out.println("  removed: " + buffer.dequeue().getPacketId());
        System.out.println("  removed: " + buffer.dequeue().getPacketId());
        System.out.println("  " + buffer.status());

        // ---------- STEP 4: Enqueue P105 and P106 ----------
        System.out.println("\n=== STEP 4: Enqueue P105 and P106 (wrap-around) ===");
        buffer.enqueue(p105);
        buffer.enqueue(p106);
        System.out.println("  " + buffer.status());
        buffer.displayAll();

        // ---------- STEP 5: Enqueue P107 ----------
        System.out.println("\n=== STEP 5: Enqueue P107 (full -> expansion) ===");
        System.out.println("  before: " + buffer.status());
        buffer.enqueue(p107);
        System.out.println("  after : " + buffer.status());
        buffer.displayAll();

        // ---------- STEP 6: Display all, then dequeue all ----------
        System.out.println("\n=== STEP 6: Display all, then dequeue all ===");
        buffer.displayAll();
        while (!buffer.isEmpty())
            System.out.println("  forwarded: " + buffer.dequeue());
        System.out.println("  " + buffer.status());

        // ---------- STEP 7: Call expandCapacity() separately ----------
        System.out.println("\n=== STEP 7: Call expandCapacity() separately ===");
        System.out.println("  before: " + buffer.status());
        buffer.expandCapacity();
        System.out.println("  after : " + buffer.status());

        // Extra check: the queue is empty after step 6, so add 3 packets
        // to prove that order and size stay unchanged after expansion.
        buffer.enqueue(new packet("10.1.1.1", "10.1.1.2", "TCP"));    // P108
        buffer.enqueue(new packet("10.1.1.3", "10.1.1.4", "UDP"));    // P109
        buffer.enqueue(new packet("10.1.1.5", "10.1.1.6", "ICMP"));   // P110
        System.out.println("  with 3 packets inside, before: " + buffer.status());
        buffer.displayAll();
        buffer.expandCapacity();
        System.out.println("  with 3 packets inside, after : " + buffer.status());
        buffer.displayAll();
    }
}
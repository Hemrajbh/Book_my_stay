import java.util.*;

public class UC11 {

    static class Reservation {
        private String guestName;
        private String roomType;

        public Reservation(String guestName, String roomType) {
            this.guestName = guestName;
            this.roomType = roomType;
        }

        public String getGuestName() {
            return guestName;
        }

        public String getRoomType() {
            return roomType;
        }
    }

    static class BookingRequestQueue {
        private Queue<Reservation> queue = new LinkedList<>();

        public void add(Reservation r) {
            queue.offer(r);
        }

        public Reservation get() {
            return queue.poll();
        }

        public boolean isEmpty() {
            return queue.isEmpty();
        }
    }

    static class RoomInventory {
        private Map<String, Integer> rooms = new HashMap<>();

        public RoomInventory() {
            rooms.put("Single", 2);
            rooms.put("Double", 2);
            rooms.put("Suite", 1);
        }

        public boolean allocate(String type) {
            int count = rooms.get(type);
            if (count > 0) {
                rooms.put(type, count - 1);
                return true;
            }
            return false;
        }
    }

    static class RoomAllocationService {
        public void allocateRoom(Reservation r, RoomInventory inventory) {
            if (inventory.allocate(r.getRoomType())) {
                System.out.println("Allocated " + r.getRoomType() + " to " + r.getGuestName());
            } else {
                System.out.println("No rooms available for " + r.getGuestName());
            }
        }
    }

    static class ConcurrentBookingProcessor implements Runnable {

        private BookingRequestQueue queue;
        private RoomInventory inventory;
        private RoomAllocationService service;

        public ConcurrentBookingProcessor(
                BookingRequestQueue queue,
                RoomInventory inventory,
                RoomAllocationService service) {
            this.queue = queue;
            this.inventory = inventory;
            this.service = service;
        }

        public void run() {
            while (true) {
                Reservation r;

                synchronized (queue) {
                    if (queue.isEmpty()) break;
                    r = queue.get();
                }

                synchronized (inventory) {
                    service.allocateRoom(r, inventory);
                }
            }
        }
    }

    public static void main(String[] args) {

        BookingRequestQueue queue = new BookingRequestQueue();
        RoomInventory inventory = new RoomInventory();
        RoomAllocationService service = new RoomAllocationService();

        queue.add(new Reservation("Abhi", "Single"));
        queue.add(new Reservation("Subha", "Single"));
        queue.add(new Reservation("Vannathi", "Single"));
        queue.add(new Reservation("John", "Double"));

        Thread t1 = new Thread(new ConcurrentBookingProcessor(queue, inventory, service));
        Thread t2 = new Thread(new ConcurrentBookingProcessor(queue, inventory, service));

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted");
        }
    }
}
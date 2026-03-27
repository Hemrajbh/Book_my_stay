import java.util.*;

public class UC10 {

    static class RoomInventory {
        private Map<String, Integer> rooms = new HashMap<>();

        public RoomInventory() {
            rooms.put("Single", 5);
            rooms.put("Double", 3);
            rooms.put("Suite", 2);
        }

        public Map<String, Integer> getRooms() {
            return rooms;
        }

        public void increase(String type) {
            rooms.put(type, rooms.get(type) + 1);
        }
    }

    static class CancellationService {
        private Stack<String> releasedRoomIds;
        private Map<String, String> reservationRoomTypeMap;

        public CancellationService() {
            releasedRoomIds = new Stack<>();
            reservationRoomTypeMap = new HashMap<>();
        }

        public void registerBooking(String reservationId, String roomType) {
            reservationRoomTypeMap.put(reservationId, roomType);
        }

        public void cancelBooking(String reservationId, RoomInventory inventory) {
            if (!reservationRoomTypeMap.containsKey(reservationId)) {
                System.out.println("Invalid reservation");
                return;
            }

            String roomType = reservationRoomTypeMap.get(reservationId);

            String releasedId = roomType + "-1";
            releasedRoomIds.push(releasedId);

            inventory.increase(roomType);

            reservationRoomTypeMap.remove(reservationId);

            System.out.println("Booking cancelled successfully. Inventory restored for room type: " + roomType);
        }

        public void showRollbackHistory() {
            System.out.println("Rollback History (Most Recent First):");
            while (!releasedRoomIds.isEmpty()) {
                System.out.println("Released Reservation ID: " + releasedRoomIds.pop());
            }
        }
    }

    public static void main(String[] args) {

        System.out.println("Booking Cancellation");

        RoomInventory inventory = new RoomInventory();
        CancellationService service = new CancellationService();

        service.registerBooking("R1", "Single");

        service.cancelBooking("R1", inventory);

        service.showRollbackHistory();

        System.out.println("Updated Single Room Availability: " + inventory.getRooms().get("Single"));
    }
}
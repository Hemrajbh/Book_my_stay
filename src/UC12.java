import java.io.*;
import java.util.*;

public class UC12 {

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

        public void setRoom(String type, int count) {
            rooms.put(type, count);
        }
    }

    static class FilePersistenceService {

        public void saveInventory(RoomInventory inventory, String filePath) {
            try {
                BufferedWriter writer = new BufferedWriter(new FileWriter(filePath));
                for (Map.Entry<String, Integer> entry : inventory.getRooms().entrySet()) {
                    writer.write(entry.getKey() + "=" + entry.getValue());
                    writer.newLine();
                }
                writer.close();
                System.out.println("Inventory saved");
            } catch (IOException e) {
                System.out.println("Error saving inventory");
            }
        }

        public void loadInventory(RoomInventory inventory, String filePath) {
            try {
                BufferedReader reader = new BufferedReader(new FileReader(filePath));
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split("=");
                    inventory.setRoom(parts[0], Integer.parseInt(parts[1]));
                }
                reader.close();
                System.out.println("Inventory loaded");
            } catch (IOException e) {
                System.out.println("No previous data found, using default");
            }
        }
    }

    public static void main(String[] args) {

        String file = "inventory.txt";

        RoomInventory inventory = new RoomInventory();
        FilePersistenceService service = new FilePersistenceService();

        service.loadInventory(inventory, file);

        System.out.println("Current Inventory:");
        for (Map.Entry<String, Integer> entry : inventory.getRooms().entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        inventory.setRoom("Single", inventory.getRooms().get("Single") - 1);

        service.saveInventory(inventory, file);
    }
}

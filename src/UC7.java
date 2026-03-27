import java.util.*;

public class UC7 {

    static class AddOnService {
        private String serviceName;
        private double cost;

        public AddOnService(String serviceName, double cost) {
            this.serviceName = serviceName;
            this.cost = cost;
        }

        public String getServiceName() {
            return serviceName;
        }

        public double getCost() {
            return cost;
        }
    }

    static class AddOnServiceManager {
        private Map<String, List<AddOnService>> servicesByReservation;

        public AddOnServiceManager() {
            servicesByReservation = new HashMap<>();
        }

        public void addService(String reservationId, AddOnService service) {
            servicesByReservation
                    .computeIfAbsent(reservationId, k -> new ArrayList<>())
                    .add(service);
        }

        public double calculateTotalServiceCost(String reservationId) {
            double total = 0;
            List<AddOnService> services = servicesByReservation.get(reservationId);

            if (services != null) {
                for (AddOnService s : services) {
                    total += s.getCost();
                }
            }
            return total;
        }

        public void displayServices(String reservationId) {
            List<AddOnService> services = servicesByReservation.get(reservationId);

            if (services != null) {
                for (AddOnService s : services) {
                    System.out.println("Service: " + s.getServiceName() + ", Cost: " + s.getCost());
                }
            }
        }
    }

    public static void main(String[] args) {

        System.out.println("Add-On Service Selection");

        String reservationId = "R1";

        AddOnServiceManager manager = new AddOnServiceManager();

        AddOnService s1 = new AddOnService("Breakfast", 500);
        AddOnService s2 = new AddOnService("Spa", 1500);
        AddOnService s3 = new AddOnService("Airport Pickup", 800);

        manager.addService(reservationId, s1);
        manager.addService(reservationId, s2);
        manager.addService(reservationId, s3);

        manager.displayServices(reservationId);

        double total = manager.calculateTotalServiceCost(reservationId);

        System.out.println("Total Add-On Cost: " + total);
    }
}
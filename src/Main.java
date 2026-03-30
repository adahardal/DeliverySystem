import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<DeliverableItem> items = new ArrayList<>();

        items.add(new PackageItem("Electronics", 15.0, Priority.HIGH, 50.0));
        items.add(new PackageItem("Furniture", 25.0, Priority.LOW, 50.0));

        items.add(new DocumentItem("Contract", 20, Priority.MEDIUM, 10.0));
        items.add(new DocumentItem("Archive", 150, Priority.LOW, 10.0));

        items.add(new FragileItem("Vase", true, Priority.HIGH, 40.0));
        items.add(new FragileItem("Mirror", false, Priority.MEDIUM, 40.0));

        items.add(new FoodItem("Pizza", false, Priority.MEDIUM, 20.0));
        items.add(new FoodItem("Milk", true, Priority.LOW, 5.0));

        double totalCost = 0;
        int rejectedCount = 0;
        DeliverableItem mostExpensiveItem = null;

        int lowCount = 0;
        int mediumCount = 0;
        int highCount = 0;

        for (DeliverableItem item : items) {
            Priority p = item.getPriority();
            if (p == Priority.LOW) lowCount++;
            else if (p == Priority.MEDIUM) mediumCount++;
            else if (p == Priority.HIGH) highCount++;

            if (item.canDeliver()) {
                double cost = item.deliveryCost();
                System.out.println("Delivering: " + item.getInfo() + " | Cost: " + cost);

                totalCost += cost;

                if (mostExpensiveItem == null || cost > mostExpensiveItem.deliveryCost()) {
                    mostExpensiveItem = item;
                }
            } else {
                System.out.println("Item rejected: " + item.getInfo());
                rejectedCount++;
            }
        }

        System.out.println("\n--- DELIVERY REPORT ---");
        System.out.println("Rejected items count: " + rejectedCount);
        System.out.println("Total delivery cost: " + totalCost);

        if (mostExpensiveItem != null) {
            System.out.println("Most expensive item: " + mostExpensiveItem.getInfo() +
                    " (Cost: " + mostExpensiveItem.deliveryCost() + ")");
        }

        System.out.println("\n--- PRIORITY REPORT ---");
        System.out.println("LOW: " + lowCount);
        System.out.println("MEDIUM: " + mediumCount);
        System.out.println("HIGH: " + highCount);
    }
}
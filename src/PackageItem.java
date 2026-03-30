public class PackageItem implements DeliverableItem {
    public String name;
    public double weight;
    public Priority priority;
    double baseCost;

    public PackageItem(String name, double weight, Priority priority, double v) {
        this.name = name;
        this.weight = weight;
        this.priority = priority;
    }
    public boolean canDeliver() {
        return weight <= 20;
}
    public double deliveryCost(){
        double cost = baseCost + weight;

        if (priority == Priority.MEDIUM) {
            cost += 5;
        } else if (priority == Priority.HIGH) {
            cost += 10;
        }
        return cost;
    }

    @Override
    public String getInfo() {
        return "Package: " + name + " | Weight: " + weight + "kg | Priority: " + priority;
    }
    @Override
    public Priority getPriority() {
        return priority;
    }
}

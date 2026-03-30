public class FragileItem implements DeliverableItem {
    String name;
    boolean properlyPacked;
    Priority priority;
    double baseCost;

    public FragileItem(String name, boolean properlyPacked, Priority priority, double v) {
        this.name = name;
        this.properlyPacked = properlyPacked;
        this.priority = priority;
        this.baseCost=baseCost;
    }

    public String getName() {
        return name;
    }

    public boolean isProperlyPacked() {
        return properlyPacked;
    }

    public Priority getPriority() {
        return priority;
    }
    public boolean canDeliver(){
        if(properlyPacked){
            return true;
        }
        return false;
    }

    @Override
    public double deliveryCost() {
        double cost = baseCost;
        if (priority == Priority.HIGH) {
            cost += 10;
        }
        return cost;
    }

    @Override
    public String getInfo() {
        return "Fragile Item: " + name + " | Packed: " + properlyPacked + " | Priority: " + priority;
    }
}

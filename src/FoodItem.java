public class FoodItem implements DeliverableItem{
    String name;
    boolean expired;
    Priority priority;
    double baseCost;

    public FoodItem(String name, boolean expired, Priority priority, double v) {
        this.name = name;
        this.expired = expired;
        this.priority = priority;
    }

    public String getName() {
        return name;
    }

    public boolean isExpired() {
        return expired;
    }

    public Priority getPriority() {
        return priority;
    }
    public boolean canDeliver(){
       return !expired;
    }

    @Override
    public double deliveryCost() {
        double finalCost = baseCost;
        if (priority == Priority.MEDIUM) {
            finalCost += 3;
        } else if (priority == Priority.HIGH) {
            finalCost += 6;
        }
        return finalCost;
    }

    @Override
    public String getInfo() {
        return "Food: " + name + " | Expired: " + expired + " | Priority: " + priority;
    }
}

public interface DeliverableItem {
    boolean canDeliver();
    double deliveryCost();
    String getInfo();
    Priority getPriority();

}

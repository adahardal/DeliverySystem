public class DocumentItem implements DeliverableItem {
    String title;
    int pageCount;
    Priority priority;
    double baseCost;

    public DocumentItem(String title, int pageCount, Priority priority, double baseCost) {
        this.title = title;
        this.pageCount = pageCount;
        this.priority = priority;
        this.baseCost = baseCost;
    }

    public String getTitle() {
        return title;
    }

    public int getPageCount() {
        return pageCount;
    }

    @Override
    public Priority getPriority() {
        return priority;
    }

    public boolean canDeliver() {
        if (pageCount > 100) {
            return false;
        }
        return true;
    }

    @Override
    public double deliveryCost() {
        if (priority == Priority.MEDIUM) {
            return baseCost + 2;
        }
        if (priority == Priority.HIGH) {
            return baseCost + 4;
        }
        return baseCost;
    }

    @Override
    public String getInfo() {
        return "Document: " + title + " (" + pageCount + " pages) - Priority: " + priority;
    }
}

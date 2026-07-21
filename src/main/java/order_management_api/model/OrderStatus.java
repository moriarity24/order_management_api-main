package order_management_api.model;

public enum OrderStatus {
    PLACED,
    CANCELLED;

    @Override
    public String toString() {
        return name();
    }
}

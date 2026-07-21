package order_management_api.model;

public enum Role {
    ADMIN,
    USER;

    @Override
    public String toString() {
        return name();
    }
}

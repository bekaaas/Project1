package domain;

import java.time.LocalDateTime;

public class Application {
    private final int id;
    private final int propertyId;
    private final int clientId;

    private final ApplicationType type;
    private ApplicationStatus status;
    private final LocalDateTime createdAt;

    public Application(int id, int propertyId, int clientId, ApplicationType type) {
        this.id = id;
        this.propertyId = propertyId;
        this.clientId = clientId;
        this.type = type;
        this.status = ApplicationStatus.NEW;
        this.createdAt = LocalDateTime.now();
    }

    public int getId() { return id; }
    public int getPropertyId() { return propertyId; }
    public int getClientId() { return clientId; }
    public ApplicationType getType() { return type; }
    public ApplicationStatus getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setStatus(ApplicationStatus status) { this.status = status; }

    @Override
    public String toString() {
        return "Application{id=" + id +
                ", propertyId=" + propertyId +
                ", clientId=" + clientId +
                ", type=" + type +
                ", status=" + status +
                ", createdAt=" + createdAt +
                '}';
    }
}

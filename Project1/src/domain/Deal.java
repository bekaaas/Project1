package domain;

import java.time.LocalDateTime;

public class Deal {
    private final int id;
    private final int propertyId;
    private final int clientId;
    private final int agentId;

    private final DealType type;
    private DealStatus status;

    private final double finalPrice;
    private final LocalDateTime createdAt;

    public Deal(int id, int propertyId, int clientId, int agentId, DealType type, double finalPrice) {
        this.id = id;
        this.propertyId = propertyId;
        this.clientId = clientId;
        this.agentId = agentId;
        this.type = type;
        this.finalPrice = finalPrice;
        this.status = DealStatus.IN_PROGRESS;
        this.createdAt = LocalDateTime.now();
    }

    public int getId() { return id; }
    public int getPropertyId() { return propertyId; }
    public int getClientId() { return clientId; }
    public int getAgentId() { return agentId; }
    public DealType getType() { return type; }
    public DealStatus getStatus() { return status; }
    public double getFinalPrice() { return finalPrice; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setStatus(DealStatus status) { this.status = status; }

    @Override
    public String toString() {
        return "Deal{id=" + id +
                ", propertyId=" + propertyId +
                ", clientId=" + clientId +
                ", agentId=" + agentId +
                ", type=" + type +
                ", status=" + status +
                ", finalPrice=" + finalPrice +
                ", createdAt=" + createdAt +
                '}';
    }
}

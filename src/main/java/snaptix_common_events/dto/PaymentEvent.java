package snaptix_common_events.dto;

import lombok.Data;

@Data
public class PaymentEvent {
    private Long projectId;
    private Long ticketId;
    private String status;   // "SUCCESS" or "FAILED"
    private String reason;
}

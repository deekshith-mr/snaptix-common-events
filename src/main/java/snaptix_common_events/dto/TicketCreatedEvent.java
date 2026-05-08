package snaptix_common_events.dto;

import lombok.Data;

@Data
public class TicketCreatedEvent {
    private Long ticketId;
    private Long projectId;
    private String ticketCode;
    private String summary;
    private String priority;
}

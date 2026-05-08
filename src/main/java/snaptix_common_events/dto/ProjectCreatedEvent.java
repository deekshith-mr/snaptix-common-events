package snaptix_common_events.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.List;
@Data
@NoArgsConstructor  // ← CRITICAL for Jackson
@AllArgsConstructor
@ToString
public class ProjectCreatedEvent {
    private Long projectId;
    private String projectCode;
    private String projectName;
    private String status;
    private List<Long> memberIds;
}

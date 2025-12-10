package springboot.taskflow.payload.taskdto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import springboot.taskflow.model.ColumnID;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TaskDTO {
    private String taskId;
    private String title;
    private String description;
    private ColumnID columnId;
    private LocalDate createdAt;
    private LocalDate dueDate;
    private boolean notificationEnabled;

}

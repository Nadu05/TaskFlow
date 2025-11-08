package springboot.taskflow.mapper;

import springboot.taskflow.model.TaskEntity;
import springboot.taskflow.model.UserEntity;
import springboot.taskflow.payload.taskdto.TaskDTO;

public class TaskMappers {
    public static TaskEntity toTaskEntity(TaskDTO taskDTO, UserEntity user) {
    return TaskEntity.builder()
            .taskId(taskDTO.getTaskId())
            .columnId(taskDTO.getColumnId())
            .title(taskDTO.getTitle())
            .description(taskDTO.getDescription())
            .user(user)
            .build();
}

    public static TaskDTO toTaskResponse(TaskEntity taskEntity) {
        return TaskDTO.builder()
                .taskId(taskEntity.getTaskId())
                .columnId(taskEntity.getColumnId())
                .title(taskEntity.getTitle())
                .description(taskEntity.getDescription())
                .createdAt(taskEntity.getCreatedAt())
                .build();
    }
}

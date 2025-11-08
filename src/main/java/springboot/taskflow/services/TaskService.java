package springboot.taskflow.services;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import springboot.taskflow.mapper.TaskMappers;
import springboot.taskflow.model.TaskEntity;
import springboot.taskflow.model.UserEntity;
import springboot.taskflow.payload.taskdto.TaskDTO;
import springboot.taskflow.repositories.TaskRepository;
import springboot.taskflow.repositories.UserRepository;

import java.sql.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskService {

    @Autowired
    private   TaskRepository taskRepository;





    private final UserRepository userRepository;

    public TaskEntity findByID(String id) {
        Optional<TaskEntity> optionalTask = taskRepository.findByTaskId(id);
        if (optionalTask.isPresent()) {
            return optionalTask.get(); // Return the TaskEntity
        } else {

            throw new RuntimeException("Task not found with id: " + id);
        }
    }


    public void createTask(TaskDTO task , UserDetails user) {
        UserEntity userEntity = (UserEntity) user;
        TaskEntity newTask = TaskMappers.toTaskEntity(task ,userEntity);
        newTask.setCreatedAt(new Date(System.currentTimeMillis()));
        taskRepository.save(newTask);

    }


    public List<TaskDTO> getAllTask(UserDetails currentUser) {
        UserEntity user=(UserEntity)currentUser;

       return taskRepository.findAllByUser(user)
               .stream()
               .map(TaskMappers ::toTaskResponse)
               .collect(Collectors.toList());
    }

    public TaskDTO updateTask(String id, TaskDTO request) {

        TaskEntity existingTask= findTaskByID(id);

        existingTask.setTitle(request.getTitle());
        existingTask.setDescription(request.getDescription());
        existingTask.setColumnId(request.getColumnId());
        TaskEntity updatedTask = taskRepository.save(existingTask);
        return TaskMappers.toTaskResponse(updatedTask);
    }
    private TaskEntity findTaskByID(String id) {
        return findByID(id);
    }


    private UserEntity findUserByDetails(UserDetails userDetails) {
        return userRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found: " + userDetails.getUsername()));
    }

    public void deleteTask(String id) {
        TaskEntity deleteTask = taskRepository.findByTaskId(id).orElseThrow(
                () -> new RuntimeException("Task not found with id agfa: " + id)
        );
        taskRepository.delete(deleteTask);
    }
}

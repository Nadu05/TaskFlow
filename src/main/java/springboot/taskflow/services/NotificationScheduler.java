package springboot.taskflow.services;

import springboot.taskflow.model.TaskEntity;
import springboot.taskflow.repositories.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class NotificationScheduler {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private EmailService emailService;

    @Scheduled(cron = "0 0 8 * * *") // runs every day at 8 AM
    public void sendDueNotifications() {

        LocalDate today = LocalDate.now();
        List<TaskEntity> tasks = taskRepository.findByNotificationEnabledTrue();

        for (TaskEntity task : tasks) {

            if (task.getDueDate() == null) {
                continue;
            }

            LocalDate due = task.getDueDate();
            String userEmail = task.getUser().getEmail();
            String title = task.getTitle();

            // 2 days before due date
            if (due.equals(today.plusDays(2))) {
                emailService.sendEmail(
                        userEmail,
                        "Task due in 2 days",
                        "Your task '" + task.getTitle() + "' is due in 2 days."
                );
            }


            //  On the due date
            if (due.equals(today)) {
                emailService.sendEmail(
                        userEmail,
                        "Task due today",
                        "Your task '" + title + "' is due today."
                );
            }

            // overdue
            if (due.isBefore(today)) {
                emailService.sendEmail(
                        userEmail,
                        "Task overdue",
                        "Your task '" + task.getTitle() + "' is overdue!"
                );
            }
        }
    }
}

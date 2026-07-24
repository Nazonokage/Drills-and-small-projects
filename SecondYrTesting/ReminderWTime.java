package SecondYrTesting;

import java.util.LinkedList;
import java.util.Scanner;
import java.time.LocalTime;





import java.time.format.DateTimeFormatter;

class Task {
    private String description;
    private LocalTime alarmTime;

    public Task(String description, LocalTime alarmTime) {
        this.description = description;
        this.alarmTime = alarmTime;
    }

    public String getDescription() {
        return description;
    }

    public LocalTime getAlarmTime() {
        return alarmTime;
    }
}

public class ReminderWTime {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LinkedList<Task> taskList = new LinkedList<>();

        while (true) {
            System.out.print("Enter task description (or 'exit' to quit): ");
            String description = scanner.nextLine();

            if (description.equalsIgnoreCase("exit")) {
                break;
            }

            try {
                System.out.print("Enter alarm hour (0-23): ");
                int hour = scanner.nextInt();
                System.out.print("Enter alarm minute (0-59): ");
                int minute = scanner.nextInt();
                System.out.print("Enter alarm second (0-59): ");
                int second = scanner.nextInt();

                LocalTime alarmTime = LocalTime.of(hour, minute, second);

                // Check if alarm time is in the future
                if (alarmTime.isBefore(LocalTime.now())) {
                    System.out.println("Invalid alarm time. Please enter a future time.");
                    continue;
                }

                Task newTask = new Task(description, alarmTime);
                taskList.add(newTask);
                System.out.println("Task added successfully!");
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter valid numeric values.");
                scanner.nextLine(); // Consume newline
            }
        }

        // Wait for each alarm time
        for (Task task : taskList) {
            while (!task.getAlarmTime().equals(LocalTime.now())) {
                // Wait until alarm time is reached
            }
            System.out.println("Reminder: " + task.getDescription());
        }

        System.out.println("All reminders completed. Have a productive day!");
    }
}

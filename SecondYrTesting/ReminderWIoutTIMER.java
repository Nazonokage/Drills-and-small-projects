package SecondYrTesting;

import java.util.LinkedList;
import java.util.Scanner;

class Task {
    private String description;
    private String alarmTime;

    public Task(String description, String alarmTime) {
        this.description = description;
        this.alarmTime = alarmTime;
    }

    public String getDescription() {
        return description;
    }

    public String getAlarmTime() {
        return alarmTime;
    }
}

public class ReminderWIoutTIMER {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LinkedList<Task> taskList = new LinkedList<>();

        while (true) {
            System.out.println("Enter task description (or 'exit' to quit):");
            String description = scanner.nextLine();

            if (description.equalsIgnoreCase("exit")) {
                break;
            }

            System.out.println("Enter alarm time (e.g., '10:30 AM'):");
            String alarmTime = scanner.nextLine();

            Task newTask = new Task(description, alarmTime);
            taskList.add(newTask);
            System.out.println("Task added successfully!");
        }

        // Display all tasks
        System.out.println("\nAll Tasks:");
        for (Task task : taskList) {
            System.out.println("Task: " + task.getDescription());
            System.out.println("Alarm Time: " + task.getAlarmTime());
            System.out.println();
        }

        System.out.println("Reminder app closed. Have a productive day!");
    }
}

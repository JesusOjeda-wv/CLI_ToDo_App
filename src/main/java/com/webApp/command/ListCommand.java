package com.webApp.command;

import com.webApp.App;
import com.webApp.model.ToDoItem;
import picocli.CommandLine.Command;
import picocli.CommandLine.ParentCommand;
import java.util.List;

@Command(
        name = "list",
        description = "List all the task in the todo list"
)

public class ListCommand implements Runnable {
    @ParentCommand
    private App parent;

    @Override
    public void run() {
        List<ToDoItem> items = parent.getRepository().findAll();
        try {
            if (items.isEmpty()) {
                System.out.println("List is empty, no task");
            } else {
                for (ToDoItem item : items) {
                    System.out.println(item.getId() + " [" + item.getStatus() + "] " + item.getTitle());
                }
            }
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

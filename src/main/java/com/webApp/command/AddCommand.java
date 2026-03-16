package com.webApp.command;


import com.webApp.App;
import com.webApp.model.ToDoItem;
import com.webApp.repository.ToDoRepository;
import picocli.CommandLine.Command;
import picocli.CommandLine.ParentCommand;
import picocli.CommandLine.Parameters;
import java.util.UUID;
import java.time.Instant;

@Command(
        name = "add",
        description = "Add a new to-do item"
)

public class AddCommand implements Runnable{
    @ParentCommand
    private App parent;
    @Parameters(index = "0", description = "The to-do title")
    private String title;

    @Override
    public void run() {
        ToDoRepository repository = parent.getRepository();
        ToDoItem item = new ToDoItem();
        item.setId(UUID.randomUUID().toString());
        item.setTitle(title);
        item.setStatus("PENDING");
        item.setCreatedAt(Instant.now().toString());

        repository.save(item);
        System.out.println("Added: " + item.getId() + " - " + item.getTitle());

    }
}

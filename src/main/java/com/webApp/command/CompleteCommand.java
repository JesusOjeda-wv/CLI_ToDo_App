package com.webApp.command;

import com.webApp.App;
import com.webApp.model.ToDoItem;
import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;
import picocli.CommandLine.ParentCommand;

@Command(
        name = "complete",
        description = "Set the command as completed"
)
public class CompleteCommand implements Runnable {
    @ParentCommand
    private App parent;
    @Parameters(index = "0", description = "To-Do title")
    private String id;

    @Override
    public void run() {
        try{
            parent.getRepository().updateStatus(id, "COMPLETE");
            System.out.println("completed: " + id);
        } catch (RuntimeException e){
            System.out.println("Error: " + e.getMessage());
        }

    }
}

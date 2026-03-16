package com.webApp.command;
import com.webApp.App;
import com.webApp.repository.ToDoRepository;
import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;
import picocli.CommandLine.ParentCommand;

@Command(
        name = "delete",
        description = "delete a task from the todo list"
)
public class DeleteCommand implements Runnable {
    @ParentCommand
    private App parent;
    @Parameters(index = "0", description = "Id of the task to be deleted")
    private String id;

    @Override
    public void run() {
        try{
            parent.getRepository().delete(id);
            System.out.println("Deleted " + id);
        } catch (RuntimeException e){
            System.out.println("Error: " + e.getMessage());
        }
    }
}

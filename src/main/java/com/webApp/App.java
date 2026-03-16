package com.webApp;

import com.webApp.command.AddCommand;
import com.webApp.command.CompleteCommand;
import com.webApp.command.DeleteCommand;
import com.webApp.command.ListCommand;
import com.webApp.repository.ToDoRepository;
import picocli.CommandLine;
import picocli.CommandLine.Model.CommandSpec;
import picocli.CommandLine.Spec;


/**
 *
 */
@CommandLine.Command(
        name = "todo",
        description = "A simple command-line to-do list application",
        mixinStandardHelpOptions = true,
        subcommands = {
                AddCommand.class,
                ListCommand.class,
                CompleteCommand.class,
                DeleteCommand.class
        }
)
public class App implements Runnable {
    public ToDoRepository repository = new ToDoRepository();
    @Spec
    CommandSpec spec;


    public ToDoRepository getRepository(){
        return repository;
    }

    @Override
    public void run() {
        //print usage when no subcommand is given
        spec.commandLine().usage(System.out);
    }



    public static void main(String[] args){
        //create CommandLine with this class, execute with args, exit with the result code
        int exitCode = new CommandLine(new App()).execute(args);
        System.exit(exitCode);
    }
}

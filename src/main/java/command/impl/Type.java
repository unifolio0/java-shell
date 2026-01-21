package command.impl;

import command.Command;
import command.Commands;
import command.FileManager;
import command.InternalCommand;
import java.io.File;
import java.util.List;
import java.util.Optional;
import java.util.StringTokenizer;

public class Type extends InternalCommand {

    private static final String NAME = "type";

    @Override
    public boolean supports(String command) {
        return command.equals(NAME);
    }

    @Override
    public void execute(List<String> inputs) {
        String command = inputs.get(1);
        Optional<Command> findCommand = Commands.findCommand(command);
        if (findCommand.isPresent()) {
            Command excuteCommand = findCommand.get();
            if (excuteCommand.isBuiltIn()) {
                System.out.println(command + " is a shell builtin");
                return;
            }
        }
        File file = FileManager.findFile(command);
        if (file == null) {
            System.out.println(command + ": not found");
            return;
        }
        System.out.println(command + " is " + file.getAbsolutePath());
    }

    @Override
    public String getName() {
        return NAME;
    }
}

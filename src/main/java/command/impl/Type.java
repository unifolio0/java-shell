package command.impl;

import command.Command;
import command.Commands;
import command.InternalCommand;
import java.io.File;
import java.util.Optional;
import java.util.StringTokenizer;

public class Type extends InternalCommand {

    private static final String NAME = "type";

    @Override
    public boolean supports(String command) {
        return command.equals(NAME);
    }

    @Override
    public void execute(String input) {
        StringTokenizer tokenizer = new StringTokenizer(input);
        tokenizer.nextToken();
        String command = tokenizer.nextToken();
        Optional<Command> findCommand = Commands.findCommand(command);
        if (findCommand.isPresent()) {
            Command excuteCommand = findCommand.get();
            if (excuteCommand.isBuiltIn()) {
                System.out.println(command + " is a shell builtin");
                return;
            }
        }
        String path = System.getenv("PATH");
        if (path != null) {
            String[] directories = path.split(File.pathSeparator);

            for (String dir : directories) {
                File file = new File(dir, command);
                if (file.exists() && file.canExecute()) {
                    System.out.println(command + " is " + file.getAbsolutePath());
                    return;
                }
            }
        }
        System.out.println(command + ": not found");
    }

    @Override
    public String getName() {
        return NAME;
    }
}

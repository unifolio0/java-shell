package command.impl;

import command.Command;
import command.Commands;
import java.util.StringTokenizer;

public class Type implements Command {

    private static final String NAME = "type";

    @Override
    public boolean isBuiltin(String command) {
        return command.equals(NAME);
    }

    @Override
    public void execute(String input) {
        StringTokenizer tokenizer = new StringTokenizer(input);
        tokenizer.nextToken();
        String command = tokenizer.nextToken();
        if (Commands.isCommands(command)) {
            System.out.println(command + " is a shell builtin");
            return;
        }
        System.out.println(command + ": not found");
    }

    @Override
    public String getName() {
        return NAME;
    }
}

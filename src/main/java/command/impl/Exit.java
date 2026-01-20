package command.impl;

import command.Command;

public class Exit implements Command {

    private static final String NAME = "exit";

    @Override
    public boolean isBuiltin(String command) {
        return command.equals(NAME);
    }

    @Override
    public void execute(String input) {
        System.exit(0);
    }

    @Override
    public String getName() {
        return NAME;
    }
}

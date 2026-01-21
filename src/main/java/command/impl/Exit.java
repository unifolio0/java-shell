package command.impl;

import command.InternalCommand;

public class Exit extends InternalCommand {

    private static final String NAME = "exit";

    @Override
    public boolean supports(String command) {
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

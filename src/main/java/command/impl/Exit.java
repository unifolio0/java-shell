package command.impl;

import command.InternalCommand;
import java.util.List;

public class Exit extends InternalCommand {

    private static final String NAME = "exit";

    @Override
    public boolean supports(String command) {
        return command.equals(NAME);
    }

    @Override
    public void execute(List<String> inputs) {
        System.exit(0);
    }

    @Override
    public String getName() {
        return NAME;
    }
}

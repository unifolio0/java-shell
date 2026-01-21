package shell.command.impl;

import java.util.List;
import shell.command.InternalCommand;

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
}

package shell.command.impl;

import java.util.List;
import shell.command.InternalCommand;

public class Pwd extends InternalCommand {

    private static final String NAME = "pwd";

    @Override
    public boolean supports(String command) {
        return command.equals(NAME);
    }

    @Override
    public void execute(List<String> inputs) {
        String currentDir = System.getProperty("user.dir");
        System.out.println(currentDir);
    }
}

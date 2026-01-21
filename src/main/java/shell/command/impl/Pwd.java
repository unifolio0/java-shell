package shell.command.impl;

import java.nio.file.Paths;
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
        String currentDir = Paths.get("").toAbsolutePath().toString();
        System.out.println(currentDir);
    }
}

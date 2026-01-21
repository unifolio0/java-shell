package shell.command.impl;

import java.util.List;
import shell.command.InternalCommand;

public class Echo extends InternalCommand {

    private static final String NAME = "echo";

    @Override
    public boolean supports(String command) {
        return command.equals(NAME);
    }

    @Override
    public void execute(List<String> inputs) {
        for (int i = 1; i < inputs.size(); i++) {
            System.out.print(inputs.get(i) + " ");
        }
        System.out.println();
    }
}

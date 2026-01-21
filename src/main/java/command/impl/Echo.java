package command.impl;

import command.InternalCommand;
import java.util.List;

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

    @Override
    public String getName() {
        return NAME;
    }
}

package command.impl;

import command.Command;
import java.util.StringTokenizer;

public class Echo implements Command {

    private static final String NAME = "echo";

    @Override
    public boolean isBuiltin(String command) {
        return command.equals(NAME);
    }

    @Override
    public void execute(String input) {
        StringTokenizer tokenizer = new StringTokenizer(input);
        tokenizer.nextToken();
        while (tokenizer.hasMoreTokens()) {
            System.out.print(tokenizer.nextToken() + " ");
        }
        System.out.println();
    }

    @Override
    public String getName() {
        return NAME;
    }
}

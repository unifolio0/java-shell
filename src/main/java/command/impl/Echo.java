package command.impl;

import command.InternalCommand;
import java.util.StringTokenizer;

public class Echo extends InternalCommand {

    private static final String NAME = "echo";

    @Override
    public boolean supports(String command) {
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

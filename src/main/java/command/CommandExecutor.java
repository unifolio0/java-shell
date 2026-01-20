package command;

import java.util.StringTokenizer;

public class CommandExecutor {

    public void excute(String input) {
        StringTokenizer tokenizer = new StringTokenizer(input);
        String inputCommand = tokenizer.nextToken();
        for (Command command : Commands.getCommands()) {
            if (command.isBuiltin(inputCommand)) {
                command.execute(input);
                return;
            }
        }
        System.out.println(inputCommand + ": command not found");
    }
}

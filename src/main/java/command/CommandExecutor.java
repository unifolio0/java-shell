package command;

import java.util.Optional;
import java.util.StringTokenizer;

public class CommandExecutor {

    public void excute(String input) {
        StringTokenizer tokenizer = new StringTokenizer(input);
        if (!tokenizer.hasMoreTokens()) {
            return;
        }
        String inputCommand = tokenizer.nextToken();
        Optional<Command> findCommand = Commands.findCommand(inputCommand);
        if (findCommand.isPresent()) {
            findCommand.get().execute(input);
            return;
        }
        System.out.println(inputCommand + ": command not found");
    }
}

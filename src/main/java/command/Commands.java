package command;

import command.impl.Echo;
import command.impl.Exit;
import command.impl.Type;
import java.util.List;

public class Commands {

    private static final List<Command> commands = List.of(
            new Type(), new Echo(), new Exit()
    );

    private Commands() {}

    public static List<Command> getCommands() {
        return commands;
    }

    public static boolean isCommands(String command) {
        return commands.stream()
                .anyMatch(c -> c.getName().equals(command));
    }
}

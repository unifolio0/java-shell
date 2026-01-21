package command;

import command.impl.Echo;
import command.impl.Exit;
import command.impl.Type;
import java.util.List;
import java.util.Optional;

public class Commands {

    private static final List<Command> commands = List.of(
            new Type(), new Echo(), new Exit()
    );

    private Commands() {}

    public static boolean isCommands(String command) {
        return commands.stream()
                .anyMatch(c -> c.getName().equals(command));
    }

    public static Optional<Command> findCommand(String command) {
        return commands.stream()
                .filter(c -> c.supports(command))
                .findFirst();
    }
}

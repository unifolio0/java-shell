package shell.command;

import java.util.List;
import java.util.Optional;
import shell.command.impl.Cd;
import shell.command.impl.Echo;
import shell.command.impl.Exit;
import shell.command.impl.Pwd;
import shell.command.impl.Type;

public class Commands {

    private static final List<Command> commands = List.of(
            new Type(), new Echo(), new Exit(), new Pwd(), new Cd()
    );

    private Commands() {
    }

    public static boolean isCommands(String command) {
        return commands.stream()
                .anyMatch(c -> c.supports(command));
    }

    public static Optional<Command> findCommand(String command) {
        return commands.stream()
                .filter(c -> c.supports(command))
                .findFirst();
    }
}

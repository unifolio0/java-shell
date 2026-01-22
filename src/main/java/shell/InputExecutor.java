package shell;

import java.io.File;
import java.util.List;
import java.util.Optional;
import shell.command.Command;
import shell.command.Commands;
import shell.command.InputParser;

public class InputExecutor {

    public void excute(String input) {
        if (input == null || input.isEmpty()) {
            return;
        }
        List<String> inputs = InputParser.parse(input);
        if (Commands.isCommands(inputs.getFirst())) {
            Optional<Command> findCommand = Commands.findCommand(inputs.getFirst());
            if (findCommand.isPresent()) {
                findCommand.get().execute(inputs);
                return;
            }
        }
        File executablePath = FileManager.findFile(inputs.getFirst());
        if (executablePath != null) {
            ProcessBuilder pb = new ProcessBuilder(inputs);
            pb.inheritIO();
            try {
                Process process = pb.start();
                process.waitFor();
            } catch (Exception _) {
            }
            return;
        }
        System.out.println(inputs.getFirst() + ": command not found");
    }
}

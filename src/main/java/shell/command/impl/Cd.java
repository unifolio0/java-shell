package shell.command.impl;

import java.io.File;
import java.util.List;
import shell.command.InternalCommand;

public class Cd extends InternalCommand {

    private static final String NAME = "cd";

    @Override
    public boolean supports(String command) {
        return command.equals(NAME);
    }

    @Override
    public void execute(List<String> inputs) {
        String directory = inputs.get(1);
        File dir = new File(directory);

        if (dir.exists() && dir.isDirectory()) {
            System.setProperty("user.dir", dir.getAbsolutePath());
            return;
        }
        System.out.println("cd: " + directory + ": No such file or directory");
    }
}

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
        String path = inputs.get(1);
        File targetDir = getTargetDir(path);
        try {
            if (targetDir.exists() && targetDir.isDirectory()) {
                System.setProperty("user.dir", targetDir.getCanonicalPath());
                return;
            }
            System.out.println("cd: " + path + ": No such file or directory");
        } catch (Exception _) {
            System.out.println("cd: " + path + ": No such file or directory");
        }
    }

    private static File getTargetDir(String path) {
        if (path.startsWith("/")) {
            return new File(path);
        }
        if (path.startsWith("~")) {
            return new File(System.getenv("HOME"));
        }
        File currentDir = new File(System.getProperty("user.dir"));
        return new File(currentDir, path);
    }
}

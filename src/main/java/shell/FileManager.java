package shell;

import java.io.File;

public class FileManager {

    private FileManager() {
    }

    public static File findFile(String target) {
        String path = System.getenv("PATH");
        if (path != null) {
            String[] directories = path.split(File.pathSeparator);

            for (String dir : directories) {
                File file = new File(dir, target);
                if (file.exists() && file.canExecute()) {
                    return file;
                }
            }
        }
        return null;
    }
}

package command;

import java.util.List;

public interface Command {

    boolean supports(String command);
    void execute(List<String> inputs);
    String getName();
    boolean isBuiltIn();
}

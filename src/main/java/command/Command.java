package command;

public interface Command {

    boolean isBuiltin(String command);
    void execute(String input);
    String getName();
}

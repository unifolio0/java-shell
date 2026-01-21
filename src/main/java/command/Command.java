package command;

public interface Command {

    boolean supports(String command);
    void execute(String input);
    String getName();
    boolean isBuiltIn();
}

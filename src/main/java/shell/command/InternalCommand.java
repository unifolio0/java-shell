package shell.command;

public abstract class InternalCommand implements Command {

    @Override
    public boolean isBuiltIn() {
        return true;
    }
}

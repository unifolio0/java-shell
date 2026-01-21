package command;

public abstract class ExternalCommand implements Command {

    @Override
    public boolean isBuiltIn() {
        return false;
    }
}

import command.CommandExecutor;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    private static final BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws Exception {
        CommandExecutor executor = new CommandExecutor();
        while (true) {
            System.out.print("$ ");
            String input = bufferedReader.readLine();
            executor.excute(input);
        }
    }
}

import java.io.BufferedReader;
import java.io.InputStreamReader;
import shell.InputExecutor;

public class Main {

    private static final BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws Exception {
        InputExecutor executor = new InputExecutor();
        while (true) {
            System.out.print("$ ");
            String input = bufferedReader.readLine();
            executor.excute(input);
        }
    }
}

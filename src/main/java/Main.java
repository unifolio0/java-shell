import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    private static final BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
    public static void main(String[] args) throws Exception {
        while (true) {
            System.out.print("$ ");
            String input = bufferedReader.readLine();
            StringTokenizer stringTokenizer = new StringTokenizer(input);
            String command = stringTokenizer.nextToken();
            if (command.equals("exit")) {
                break;
            }
            if (command.equals("echo")) {
                while (stringTokenizer.hasMoreTokens()) {
                    System.out.print(stringTokenizer.nextToken() + " ");
                }
                System.out.println();
                continue;
            }
            System.out.println(command + ": command not found");   
        }
    }
}

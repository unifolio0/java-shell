package shell.command;

import java.util.ArrayList;
import java.util.List;

public class InputParser {

    private static final char SINGLE_QUOTE = '\'';
    private static final char DOUBLE_QUOTE = '"';
    private static final char BACKSLASH = '\\';
    private static final char SPACE = ' ';

    public static List<String> parse(String input) {
        List<String> args = new ArrayList<>();
        StringBuilder currentArg = new StringBuilder();
        boolean insideSingleQuote = false;
        boolean insideDoubleQuote = false;
        boolean insideBackslash = false;

        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) == BACKSLASH && !insideBackslash && !insideSingleQuote) {
                if (insideDoubleQuote) {
                    if (input.charAt(i + 1) != DOUBLE_QUOTE && input.charAt(i + 1) != BACKSLASH) {
                        currentArg.append(input.charAt(i));
                    }
                    insideBackslash = true;
                } else {
                    insideBackslash = true;
                }
            } else if (insideBackslash) {
                currentArg.append(input.charAt(i));
                insideBackslash = false;
            } else if (input.charAt(i) == SINGLE_QUOTE) {
                if (insideDoubleQuote) {
                    currentArg.append(input.charAt(i));
                } else {
                    insideSingleQuote = !insideSingleQuote;
                }
            } else if (input.charAt(i) == DOUBLE_QUOTE) {
                if (insideSingleQuote) {
                    currentArg.append(input.charAt(i));
                } else {
                    insideDoubleQuote = !insideDoubleQuote;
                }
            } else if (input.charAt(i) == SPACE && !insideSingleQuote && !insideDoubleQuote) {
                if (!currentArg.isEmpty()) {
                    args.add(currentArg.toString());
                    currentArg = new StringBuilder();
                }
            } else {
                currentArg.append(input.charAt(i));
            }
        }

        if (!currentArg.isEmpty()) {
            args.add(currentArg.toString());
        }
        return args;
    }
}

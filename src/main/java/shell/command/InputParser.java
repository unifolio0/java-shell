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

        for (char c : input.toCharArray()) {
            if (c == BACKSLASH && !insideBackslash && !insideSingleQuote && !insideDoubleQuote) {
                insideBackslash = true;
            } else if (insideBackslash) {
                currentArg.append(c);
                insideBackslash = false;
            } else if (c == SINGLE_QUOTE) {
                if (insideDoubleQuote) {
                    currentArg.append(c);
                } else {
                    insideSingleQuote = !insideSingleQuote;
                }
            } else if (c == DOUBLE_QUOTE) {
                if (insideSingleQuote) {
                    currentArg.append(c);
                } else {
                    insideDoubleQuote = !insideDoubleQuote;
                }
            } else if (c == SPACE && !insideSingleQuote && !insideDoubleQuote) {
                if (!currentArg.isEmpty()) {
                    args.add(currentArg.toString());
                    currentArg = new StringBuilder();
                }
            } else {
                currentArg.append(c);
            }
        }

        if (!currentArg.isEmpty()) {
            args.add(currentArg.toString());
        }
        return args;
    }
}

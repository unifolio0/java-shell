package shell.command;

import java.util.ArrayList;
import java.util.List;

public class InputParser {

    private static final char SINGLE_QUOTE = '\'';
    private static final char DOUBLE_QUOTE = '"';
    private static final char BACKSLASH = '\\';

    private enum State {
        DEFAULT,
        INSIDE_SINGLE_QUOTE,
        INSIDE_DOUBLE_QUOTE
    }

    public static List<String> parse(String input) {
        List<String> args = new ArrayList<>();
        StringBuilder currentArg = new StringBuilder();
        State state = State.DEFAULT;

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            switch (state) {
                case DEFAULT:
                    if (c == SINGLE_QUOTE) {
                        state = State.INSIDE_SINGLE_QUOTE;
                    } else if (c == DOUBLE_QUOTE) {
                        state = State.INSIDE_DOUBLE_QUOTE;
                    } else if (c == BACKSLASH) {
                        if (i + 1 < input.length()) {
                            currentArg.append(input.charAt(++i));
                        }
                    } else if (Character.isWhitespace(c)) {
                        if (!currentArg.isEmpty()) {
                            args.add(currentArg.toString());
                            currentArg.setLength(0);
                        }
                    } else {
                        currentArg.append(c);
                    }
                    break;

                case INSIDE_SINGLE_QUOTE:
                    if (c == SINGLE_QUOTE) {
                        state = State.DEFAULT;
                    } else {
                        currentArg.append(c);
                    }
                    break;

                case INSIDE_DOUBLE_QUOTE:
                    if (c == DOUBLE_QUOTE) {
                        state = State.DEFAULT;
                    } else if (c == BACKSLASH) {
                        if (i + 1 < input.length()) {
                            char nextChar = input.charAt(i + 1);
                            if (nextChar == DOUBLE_QUOTE || nextChar == BACKSLASH) {
                                currentArg.append(nextChar);
                                i++;
                            } else {
                                currentArg.append(c);
                            }
                        } else {
                            currentArg.append(c);
                        }
                    } else {
                        currentArg.append(c);
                    }
                    break;
            }
        }

        if (!currentArg.isEmpty()) {
            args.add(currentArg.toString());
        }
        return args;
    }
}

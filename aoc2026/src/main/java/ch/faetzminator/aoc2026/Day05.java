package ch.faetzminator.aoc2026;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import ch.faetzminator.aocutil.PuzzleUtil;
import ch.faetzminator.aocutil.ScannerUtil;
import ch.faetzminator.aocutil.Timer;

public class Day05 {

    public static void main(final String[] args) {
        final Day05 puzzle = new Day05();
        final String line = ScannerUtil.readNonBlankLine();
        final Timer timer = PuzzleUtil.start();
        puzzle.parseLine(line);
        final long solution = puzzle.getSolution();
        PuzzleUtil.end(solution, timer);
    }

    private final MicrowaveOven oven = new MicrowaveOven();
    private final Set<Long> displayValues = new HashSet<>();

    public void parseLine(final String line) {
        final ButtonParser parser = new ButtonParser();
        executeAll(List.of(line.split(" ")).stream().map(input -> parser.parse(input)).toList());
    }

    private void executeAll(final Collection<Operation> operations) {
        execute();
        for (final Operation operation : operations) {
            execute(operation);
        }
        for (final Operation operation : operations) {
            for (final Operation operation2 : operations) {
                execute(operation, operation2);
            }
        }
        for (final Operation operation : operations) {
            for (final Operation operation2 : operations) {
                for (final Operation operation3 : operations) {
                    execute(operation, operation2, operation3);
                }
            }
        }
    }

    private void execute(final Operation... operations) {
        for (final Operation operation : operations) {
            oven.execute(operation);
        }
        displayValues.add(oven.getDisplayValue());
        oven.reset();
    }

    public long getSolution() {
        long solution = 0L;
        for (final long value : displayValues) {
            solution += value;
        }
        return solution;
    }

    private static interface Operation {

        public long execute(final long previous);
    }

    private static class MicrowaveOven {

        private long value;

        public long getDisplayValue() {
            return value;
        }

        private boolean setValue(final long value) {
            this.value = value;
            return true;
        }

        public boolean execute(final Operation operation) {
            return setValue(operation.execute(value));
        }

        public void reset() {
            value = 0L;
        }
    }

    private static class ButtonParser {

        private static enum Button {

            APPEND("(\\d)", matcher -> new Operation() {
                private final String value = matcher.group(1);

                @Override
                public long execute(final long previous) {
                    return Long.parseLong(String.valueOf(previous) + value);
                }
            }),
            MULTIPLY("\\*(\\d)", matcher -> new Operation() {
                private final long value = Long.parseLong(matcher.group(1));

                @Override
                public long execute(final long previous) {
                    return previous * value;
                }
            }),
            DIVIDE("/(\\d)", matcher -> new Operation() {
                private final long value = Long.parseLong(matcher.group(1));

                @Override
                public long execute(final long previous) {
                    return previous / value;
                }
            }),
            REPLACE("(\\d)->(\\d)", matcher -> new Operation() {
                private final char oldChar = matcher.group(1).charAt(0);
                private final char newChar = matcher.group(2).charAt(0);

                @Override
                public long execute(final long previous) {
                    return Long.parseLong(String.valueOf(previous).replace(oldChar, newChar));
                }
            }),
            OCTAL("oct", matcher -> previous -> Long.parseLong(Long.toOctalString(previous))),
            BACKSPACE("bksp", matcher -> previous -> previous / 10L),
            ;

            private final Pattern pattern;
            private final Function<Matcher, Operation> function;

            private Button(final String pattern, final Function<Matcher, Operation> function) {
                this.pattern = Pattern.compile("\\[" + pattern + "\\]");
                this.function = function;
            }

            public Operation parse(final String input) {
                final Matcher matcher = pattern.matcher(input);
                return matcher.matches() ? function.apply(matcher) : null;
            }
        }

        public Operation parse(final String input) {
            for (final Button button : Button.values()) {
                final Operation operation = button.parse(input);
                if (operation != null) {
                    return operation;
                }
            }
            throw new IllegalArgumentException("input: " + input);
        }
    }
}

package org.example.tasks;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;

public class ItsTheFinalCountdownTututuuDuu {

    public static final Comparator<Integer> ABS_COMPARATOR
            = (first, second) -> Integer.compare(
                    Math.abs(second),
                    Math.abs(first)
            );

    public static final Comparator<String> SUDO_COMPARATOR
            = (first, second) -> {
                boolean firstHasSudo = first.contains("sudo");
                boolean secondHasSudo = second.contains("sudo");

                if (firstHasSudo == secondHasSudo) {
                    return 0;
                }

                return firstHasSudo ? -1 : 1;
            };

    public static long countMoreThanFive(Collection<Integer> numbers) {
        return numbers.stream()
                .filter(number -> number > 5)
                .count();
    }

    public static Integer[] toIntegers(String[] values) {
        return Arrays.stream(values)
                .filter(value -> value.matches("\\d+"))
                .map(Integer::valueOf)
                .toArray(Integer[]::new);
    }
}
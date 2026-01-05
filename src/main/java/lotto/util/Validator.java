package lotto.util;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Validator {

    public static void validateBlank(String input, ErrorMessage errorMessage) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(errorMessage.getMessage());
        }
    }

    public static int parseInt(String input, ErrorMessage errorMessage) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(errorMessage.getMessage());
        }
    }

    public static void validatePositive(int value, ErrorMessage errorMessage) {
        if (value <= 0) {
            throw new IllegalArgumentException(errorMessage.getMessage());
        }
    }

    public static <T> void validateDuplication(List<T> numbers, ErrorMessage errorMessage) {
        Set<T> removedDuplication = new HashSet<>(numbers);
        if (removedDuplication.size() != numbers.size()) {
            throw new IllegalArgumentException(errorMessage.getMessage());
        }
    }
}

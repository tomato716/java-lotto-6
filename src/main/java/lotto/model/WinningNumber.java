package lotto.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lotto.util.ErrorMessage;

public class WinningNumber {
    private final List<Integer> numbers;

    public WinningNumber(String input) {
        List<Integer> numbers = split(input);
        validateDuplication(numbers);
        validateSize(numbers);
        this.numbers = numbers;
    }

    public List<Integer> getNumbers() {
        return List.copyOf(numbers);
    }

    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException(ErrorMessage.OVER_LOTTO_SIZE.getMessage());
        }
    }

    private List<Integer> split(String input) {
        List<String> split = new ArrayList<>(List.of(input.split(",", -1)));
        validate(split);

        return split.stream()
                .map(Integer::parseInt)
                .toList();
    }

    private void validate(List<String> split) {
        for (String value : split) {
            validateBlank(value);
            int number = parseInt(value);
            validatePositive(number);
            validateRange(number);
        }
    }

    private void validateBlank(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(ErrorMessage.INPUT_BLANK.getMessage());
        }
    }

    private int parseInt(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INPUT_NOT_NUMBER.getMessage());
        }
    }

    private void validatePositive(int value) {
        if (value <= 0) {
            throw new IllegalArgumentException(ErrorMessage.NOT_POSITIVE_NUMBER.getMessage());
        }
    }

    private void validateRange(int value) {
        if (value < 1 || value > 45) {
            throw new IllegalArgumentException(ErrorMessage.OUT_LOTTO_RANGE.getMessage());
        }
    }

    private void validateDuplication(List<Integer> numbers) {
        Set<Integer> removedDuplication = new HashSet<>(numbers);
        if (removedDuplication.size() != numbers.size()) {
            throw new IllegalArgumentException(ErrorMessage.DUPLICATE_NUMBER.getMessage());
        }
    }
}

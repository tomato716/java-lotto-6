package lotto.model;

import lotto.util.ErrorMessage;

public class Amount {
    private final int value;

    public Amount(String input) {
        this.value = validate(input);
    }

    public int getValue() {
        return value;
    }

    private int validate(String input) {
        validateBlank(input);
        int value = parseInt(input);
        validatePositive(value);
        validateUnit(value);

        return value;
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

    private void validateUnit(int value) {
        if ((value % 1_000) != 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_AMOUNT_UNIT.getMessage());
        }
    }
}

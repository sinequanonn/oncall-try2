package oncall.utils;

import oncall.exception.ErrorMessage;

import java.util.List;

public class Validator {
    public static void validateMonthAndDayOfWeek(List<String> input) {
        if (input.size() != 2) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_INPUT.getMessage());
        }
    }

    public static void validateCrewSize(List<String> crews) {
        if (crews.size() < 5 || crews.size() > 35) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_INPUT.getMessage());
        }
    }
}

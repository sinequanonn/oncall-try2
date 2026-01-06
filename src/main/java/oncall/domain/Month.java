package oncall.domain;

import oncall.exception.ErrorMessage;

public enum Month {
    JANUARY(1, 31),
    February(2, 28),
    MARCH(3, 31),
    APRIL(4, 30),
    MAY(5, 31),
    JUNE(6, 30),
    JULY(7, 31),
    AUGUST(8, 31),
    SEPTEMBER(9, 30),
    OCTOBER(10, 31),
    NOVEMBER(11, 30),
    DECEMBER(12, 31),;

    private final int month;
    private final int lastDay;

    Month(final int month, final int lastDay) {
        this.month = month;
        this.lastDay = lastDay;
    }

    public static Month of(int month) {
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_INPUT.getMessage());
        }
        return Month.values()[month - 1];
    }

    public int getMonth() {
        return month;
    }

    public int getLastDay() {
        return lastDay;
    }
}

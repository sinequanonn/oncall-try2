package oncall.domain;

import java.util.Arrays;

public enum DayOfWeek {
    MON("월"),
    TUE("화"),
    WED("수"),
    THUR("목"),
    FRI("금"),
    SAT("토"),
    SUN("일"),
    ;

    public final String dayOfWeek;

    DayOfWeek(final String dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }

    public static boolean contains(String input) {
        return Arrays.stream(DayOfWeek.values())
                .anyMatch(dayOfWeek -> dayOfWeek.dayOfWeek.equals(input));
    }
}

package oncall.domain;

public class OnCall {
    private final String name;
    private final int day;
    private final String dayOfWeek;
    private final boolean isHoliday;

    public OnCall(String name, int day, String dayOfWeek, boolean isHoliday) {
        this.name = name;
        this.day = day;
        this.dayOfWeek = dayOfWeek;
        this.isHoliday = isHoliday;
    }

    public String getName() {
        return name;
    }

    public int getDay() {
        return day;
    }

    public String getDayOfWeek() {
        return dayOfWeek;
    }

    public boolean isHoliday() {
        return isHoliday;
    }
}

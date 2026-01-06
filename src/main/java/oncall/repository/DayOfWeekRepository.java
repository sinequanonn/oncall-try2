package oncall.repository;

import java.util.List;

public class DayOfWeekRepository {
    private final List<String> dayOfWeeks = List.of("월", "화", "수", "목", "금", "토", "일");
    private int order;


    public void initDayOfWeek(String dayOfWeek) {
        this.order = dayOfWeeks.indexOf(dayOfWeek);
    }

    public boolean isWeekend() {
        return dayOfWeeks.get(order).equals("토") || dayOfWeeks.get(order).equals("일");
    }

    public String getDayOfWeek() {
        String dayOfWeek = dayOfWeeks.get(order);
        updateDayOfWeekOrder();
        return dayOfWeek;
    }

    private void updateDayOfWeekOrder() {
        order = (order + 1) % 7;
    }
}

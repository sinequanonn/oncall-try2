package oncall.service;

import oncall.domain.DayOfWeek;
import oncall.domain.Month;
import oncall.exception.ErrorMessage;
import oncall.repository.DayOfWeekRepository;
import oncall.repository.ResultRepository;

public class OnCallService {
    private final ResultRepository resultRepository;
    private final DayOfWeekRepository dayOfWeekRepository;

    public OnCallService(ResultRepository resultRepository, DayOfWeekRepository dayOfWeekRepository) {
        this.resultRepository = resultRepository;
        this.dayOfWeekRepository = dayOfWeekRepository;
    }

    public void saveMonth(int month) {
        resultRepository.initMonth(Month.of(month));
    }

    public void saveDayOfWeek(String dayOfWeek) {
        if (!DayOfWeek.contains(dayOfWeek)) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_INPUT.getMessage());
        }
        dayOfWeekRepository.initDayOfWeek(dayOfWeek);
    }
}

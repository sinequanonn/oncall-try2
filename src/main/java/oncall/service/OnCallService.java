package oncall.service;

import oncall.domain.DayOfWeek;
import oncall.domain.Month;
import oncall.exception.ErrorMessage;
import oncall.repository.CrewRepository;
import oncall.repository.DayOfWeekRepository;
import oncall.repository.ResultRepository;

import java.util.List;

public class OnCallService {
    private final ResultRepository resultRepository;
    private final DayOfWeekRepository dayOfWeekRepository;
    private final CrewRepository crewRepository;

    public OnCallService(ResultRepository resultRepository, DayOfWeekRepository dayOfWeekRepository, CrewRepository crewRepository) {
        this.resultRepository = resultRepository;
        this.dayOfWeekRepository = dayOfWeekRepository;
        this.crewRepository = crewRepository;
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

    public void saveWeekdayCrews(List<String> crews) {
        crewRepository.initWeekdayCrews(crews);
    }
}

package oncall.service;

import oncall.domain.DayOfWeek;
import oncall.domain.Holiday;
import oncall.domain.Month;
import oncall.domain.OnCall;
import oncall.dto.LastCrew;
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
        validateDuplicated(crews);
        crewRepository.initWeekdayCrews(crews);
    }

    public void saveWeekendCrews(List<String> crews) {
        validateDuplicated(crews);
        crewRepository.initWeekendCrews(crews);
    }

    private void validateDuplicated(List<String> crews) {
        for (String crew : crews) {
            if (crews.stream()
                    .filter(name -> name.equals(crew))
                    .count() >= 2) {
                throw new IllegalArgumentException(ErrorMessage.INVALID_INPUT.getMessage());
            }
        }
    }

    public Month findMonth() {
        return resultRepository.findMonth();
    }

    public void makeOnCall(int month, int day, LastCrew lastCrew) {
        boolean isWeekend = dayOfWeekRepository.isWeekend();
        boolean isHoliday = Holiday.contains(month, day);

        String dayOfWeek = dayOfWeekRepository.getDayOfWeek();
        if (isWeekend) {
            makeOnCallWeekend(lastCrew, day, dayOfWeek, false);
            return;
        }
        if (isHoliday) {
            makeOnCallWeekend(lastCrew, day, dayOfWeek, true);
            return;
        }
        makeOnCallWeekday(day, lastCrew, dayOfWeek);
    }

    private void makeOnCallWeekday(int day, LastCrew lastCrew, String dayOfWeek) {
        crewRepository.checkWeekdayDuplicateWork(lastCrew.getLastCrew());
        String crewName = crewRepository.getWeekdayCrew();
        OnCall onCall = new OnCall(crewName, day, dayOfWeek, false);
        resultRepository.addOnCall(onCall);
        lastCrew.updateLastCrew(crewName);
    }

    private void makeOnCallWeekend(LastCrew lastCrew, int day, String dayOfWeek, boolean isHoliday) {
        crewRepository.checkWeekendDuplicateWork(lastCrew.getLastCrew());
        String crewName = crewRepository.getWeekendCrew();
        OnCall onCall = new OnCall(crewName, day, dayOfWeek, isHoliday);
        resultRepository.addOnCall(onCall);
        lastCrew.updateLastCrew(crewName);
    }

    public List<OnCall> findOnCalls() {
        return resultRepository.findOnCalls();
    }
}

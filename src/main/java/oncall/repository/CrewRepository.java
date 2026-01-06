package oncall.repository;

import oncall.exception.ErrorMessage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CrewRepository {
    private List<String> weekdayCrews;
    private List<String> weekendCrews;

    public void initWeekdayCrews(List<String> crews) {
        List<String> newCrews = new ArrayList<>();
        for (String crew : crews) {
            validateCrewNameSize(crew);
            newCrews.add(crew);
        }
        weekdayCrews = newCrews;
    }

    public void initWeekendCrews(List<String> crews) {
        List<String> newCrews = new ArrayList<>();
        for (String crew : crews) {
            if (!weekdayCrews.contains(crew)) {
                throw new IllegalArgumentException(ErrorMessage.INVALID_INPUT.getMessage());
            }
            newCrews.add(crew);
        }
        if (newCrews.size() != weekdayCrews.size()) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_INPUT.getMessage());
        }
        weekendCrews = newCrews;
    }

    private void validateCrewNameSize(String crew) {
        if (crew.length() > 5) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_INPUT.getMessage());
        }
    }

    public String getWeekendCrew() {
        String crew = weekendCrews.remove(0);
        weekendCrews.add(crew);
        return crew;
    }

    public String getWeekdayCrew() {
        String crew = weekdayCrews.remove(0);
        weekdayCrews.add(crew);
        return crew;
    }

    public void checkWeekendDuplicateWork(String lastCrew) {
        if (lastCrew.equals(weekendCrews.get(0))) {
            Collections.swap(weekendCrews, 0, 1);
        }
    }

    public void checkWeekdayDuplicateWork(String lastCrew) {
        if (lastCrew.equals(weekdayCrews.get(0))) {
            Collections.swap(weekdayCrews, 0, 1);
        }
    }
}

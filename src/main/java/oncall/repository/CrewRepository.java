package oncall.repository;

import oncall.exception.ErrorMessage;

import java.util.ArrayList;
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
    }

    private void validateCrewNameSize(String crew) {
        if (crew.length() > 5) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_INPUT.getMessage());
        }
    }
}

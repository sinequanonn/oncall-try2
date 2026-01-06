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

    private void validateCrewNameSize(String crew) {
        if (crew.length() > 5) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_INPUT.getMessage());
        }
    }
}

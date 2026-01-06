package oncall.repository;

import oncall.domain.Month;
import oncall.domain.OnCall;

import java.util.List;

public class ResultRepository {
    private Month month;
    private List<OnCall> onCalls;

    public void initMonth(Month month) {
        this.month = month;
    }
}

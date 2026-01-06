package oncall.repository;

import oncall.domain.Month;
import oncall.domain.OnCall;

import java.util.ArrayList;
import java.util.List;

public class ResultRepository {
    private Month month;
    private List<OnCall> onCalls;

    public void initMonth(Month month) {
        this.month = month;
        onCalls = new ArrayList<>();
    }

    public Month findMonth() {
        return month;
    }

    public List<OnCall> findOnCalls() {
        return onCalls;
    }

    public void addOnCall(OnCall onCall) {
        onCalls.add(onCall);
    }
}

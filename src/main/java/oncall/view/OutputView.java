package oncall.view;

import oncall.domain.OnCall;

import java.util.List;

public class OutputView {
    public static final String BASIC_ONCALL_FORMAT = "%d월 %d일 %s %s\n";
    public static final String HOLIDAY_ONCALL_FORMAT = "%d월 %d일 %s(휴일) %s\n";

    public void printError(String message) {
        System.out.println(message);
    }

    public void printResultOnCalls(int month, List<OnCall> onCalls) {
        for (OnCall onCall : onCalls) {
            printResultOnCall(month, onCall);
        }
    }

    private void printResultOnCall(int month, OnCall onCall) {
        if (onCall.isHoliday()) {
            System.out.printf(HOLIDAY_ONCALL_FORMAT, month, onCall.getDay(), onCall.getDayOfWeek(), onCall.getName());
            return;
        }
        System.out.printf(BASIC_ONCALL_FORMAT, month, onCall.getDay(), onCall.getDayOfWeek(), onCall.getName());
    }
}

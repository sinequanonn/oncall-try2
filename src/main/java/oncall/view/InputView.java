package oncall.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    public static final String INPUT_MONTH_DAYOFWEEK_MESSAGE = "비상 근무를 배정할 월과 시작 요일을 입력하세요> ";

    public String inputMonthAndDayOfWeek() {
        System.out.println(INPUT_MONTH_DAYOFWEEK_MESSAGE);
        return Console.readLine();
    }
}

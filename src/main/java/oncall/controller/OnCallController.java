package oncall.controller;

import oncall.domain.Month;
import oncall.domain.OnCall;
import oncall.dto.LastCrew;
import oncall.service.OnCallService;
import oncall.utils.InputConverter;
import oncall.utils.Validator;
import oncall.view.InputView;
import oncall.view.OutputView;

import java.util.List;
import java.util.function.Supplier;

public class OnCallController {
    private final InputView inputView;
    private final OutputView outputView;
    private final OnCallService onCallService;

    public OnCallController(InputView inputView, OutputView outputView, OnCallService onCallService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.onCallService = onCallService;
    }

    public void run() {
        processInputMonthAndDayOfWeek();
        processInputCrewList();

        processMakeOnCalls();
        printResult();
    }

    private void printResult() {
        Month month = onCallService.findMonth();
        List<OnCall> onCalls = onCallService.findOnCalls();
        outputView.printResultOnCalls(month.getMonth(), onCalls);
    }

    private void processMakeOnCalls() {
        Month month = onCallService.findMonth();
        LastCrew lastCrew = LastCrew.init();
        int lastDay = month.getLastDay();
        for (int day = 1; day <= lastDay; day++) {
            onCallService.makeOnCall(month.getMonth(), day, lastCrew);
        }
    }

    private void processInputCrewList() {
        while (true) {
            try {
                String weekdayCrews = inputView.inputWeekdayCrews();
                saveWeekdayCrews(weekdayCrews);
                String weekendCrews = inputView.inputWeekendCrews();
                saveWeekendCrews(weekendCrews);
                return;
            } catch (IllegalArgumentException exception) {
                outputView.printError(exception.getMessage());
            }
        }
    }

    private void saveWeekendCrews(String weekendCrews) {
        List<String> crews = InputConverter.convertInputToList(weekendCrews);
        Validator.validateCrewSize(crews);
        onCallService.saveWeekendCrews(crews);
    }

    private void saveWeekdayCrews(String weekdayCrews) {
        List<String> crews = InputConverter.convertInputToList(weekdayCrews);
        Validator.validateCrewSize(crews);
        onCallService.saveWeekdayCrews(crews);
    }

    private void processInputMonthAndDayOfWeek() {
        while (true) {
            try {
                List<String> input = inputMonthAndDayOfWeek();
                onCallService.saveMonth(InputConverter.convertStrToInt(input.get(0)));
                onCallService.saveDayOfWeek(input.get(1));
                return;
            } catch (IllegalArgumentException exception) {
                outputView.printError(exception.getMessage());
            }
        }
    }

    private List<String> inputMonthAndDayOfWeek() {
        return execute(() -> {
            List<String> input = InputConverter.convertInputToList(inputView.inputMonthAndDayOfWeek());
            Validator.validateMonthAndDayOfWeek(input);
            return input;
        });
    }

    private <T> T execute(Supplier<T> input) {
        while (true) {
            try {
                return input.get();
            } catch (IllegalArgumentException exception) {
                outputView.printError(exception.getMessage());
            }
        }
    }
}

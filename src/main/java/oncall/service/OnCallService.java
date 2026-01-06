package oncall.service;

import oncall.domain.Month;
import oncall.repository.ResultRepository;

public class OnCallService {
    private final ResultRepository resultRepository;

    public OnCallService(ResultRepository resultRepository) {
        this.resultRepository = resultRepository;
    }

    public void saveMonth(int month) {
        resultRepository.initMonth(Month.of(month));
    }
}

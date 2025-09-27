package n4d3sh1k4.expensCounter.service;


import n4d3sh1k4.expensCounter.dto.counterLog.CounterLogChangeDTO;
import n4d3sh1k4.expensCounter.dto.counterLog.CounterLogRawDTO;
import n4d3sh1k4.expensCounter.dto.counterLog.SummaryPeriod;
import n4d3sh1k4.expensCounter.dto.counterLog.SummaryResponse;
import n4d3sh1k4.expensCounter.mapper.CounterLogMapper;
import n4d3sh1k4.expensCounter.model.User;
import n4d3sh1k4.expensCounter.model.counter.CounterLog;
import n4d3sh1k4.expensCounter.repository.counterLogRepo.CounterLogRepository;
import n4d3sh1k4.expensCounter.repository.CounterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class CounterLogService {
    @Autowired
    private CounterLogMapper mapper = new CounterLogMapper();

    @Autowired
    private CounterLogRepository counterLogRepository;

    @Autowired
    private CounterService counterService;

    @Autowired
    private CounterRepository counterRepository;

    public List<CounterLog> getLogsByCounterId(UUID counterId) {
        return counterLogRepository.findByCounterId(counterId);
    }

    @Transactional
    public void saveLogs(List<CounterLog> logs, User user) {
        //  ||GPT CODE||
        counterLogRepository.saveAll(logs);

        Set<UUID> counterIds = logs.stream()
                .map(log -> log.getCounter().getId())
                .collect(Collectors.toSet());

        counterIds.forEach(counterService::saveCounterAfterLog);
    }

    @Transactional
    public void createLog(CounterLog log) {
        if (counterLogRepository.existsById(log.getId())) {
            throw new IllegalStateException("Запись с таким ID уже существует");
        }
        counterLogRepository.save(log);
        counterService.saveCounterAfterLog(log.getCounter().getId());
    }

    @Transactional
    public void saveLog(CounterLog log, User user) {
        Optional<CounterLog> optionalLog = counterLogRepository.findById(log.getId());
        if (optionalLog.isEmpty()) {
            return;
        }
        if (!log.getUser().equals(user)) {
            return;
        }
        counterLogRepository.save(log);
        counterService.saveCounterAfterLog(log.getCounter().getId());
    }

    @Transactional
    public void deleteLog(UUID id, User user) {
        Optional<CounterLog> optionalLog = counterLogRepository.findById(id);
        if (optionalLog.isEmpty()) {
            return;
        }
        CounterLog log = optionalLog.get();
        if (!log.getUser().equals(user)) {
            return;
        }
        UUID counterId = log.getCounter().getId();
        counterLogRepository.delete(log);
        counterService.saveCounterAfterLog(counterId);
    }

    @Transactional(readOnly = true)
    public List<CounterLogChangeDTO> getLogsForPeriod(UUID counterId, SummaryPeriod period, String tz) {
        List<CounterLogRawDTO> raw = counterLogRepository.findCounterLogsForPeriod(counterId.toString(), period.toString(), tz);
        return raw.stream()
            .map(r -> {
                CounterLogChangeDTO dto = new CounterLogChangeDTO();
                dto.setId(r.getId());
                dto.setCounter(r.getCounterId());
                dto.setChangeAmount(r.getChangeAmount());
                dto.setChangedAtUtc(r.getChangedAtUtc());
                dto.setTimezone(r.getTimezone());
                dto.setDescription(r.getDescription());
                return dto;
            })
            .toList();
    }
}

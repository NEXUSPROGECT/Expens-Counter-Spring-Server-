package n4d3sh1k4.expensCounter.mapper;

import n4d3sh1k4.expensCounter.dto.counterLog.CounterLogChangeDTO;
import n4d3sh1k4.expensCounter.model.User;
import n4d3sh1k4.expensCounter.model.counter.Counter;
import n4d3sh1k4.expensCounter.model.counter.CounterLog;
import n4d3sh1k4.expensCounter.repository.CounterRepository;
import n4d3sh1k4.expensCounter.repository.UserRepository;
import java.security.Principal;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.stream.Collectors;

@Component
public class CounterLogMapper {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CounterRepository counterRepository;

    // Преобразование CounterLog -> CounterLogChangeDTO
    public CounterLogChangeDTO toDto(CounterLog log) {
        if (log == null) {
            return null;
        }

        CounterLogChangeDTO dto = new CounterLogChangeDTO();
        dto.setId(log.getId());
        dto.setCounter(log.getCounter() != null ? log.getCounter().getId() : null);
        dto.setChangeAmount(log.getChangeAmount());
        dto.setChangedAtUtc(log.getChangedAtUtc());
        dto.setTimezone(log.getTimezone());
        dto.setDescription(log.getDescription());

        return dto;
    }

    // Преобразование списка CounterLog -> список CounterLogChangeDTO
    public List<CounterLogChangeDTO> toDtos(List<CounterLog> logs) {
        return logs.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    // Преобразование CounterLogChangeDTO -> CounterLog (без пользователя)
    public CounterLog fromDto(CounterLogChangeDTO dto) {
        if (dto == null) {
            return null;
        }

        Counter counter = counterRepository.findById(dto.getCounter()).orElse(null);
        CounterLog log = new CounterLog();
        log.setId(dto.getId());
        log.setChangeAmount(dto.getChangeAmount());
        log.setChangedAtUtc(dto.getChangedAtUtc());
        log.setTimezone(dto.getTimezone());
        log.setDescription(dto.getDescription());
        log.setCounter(counter);

        // Пользователь устанавливается отдельно в контроллере
        return log;
    }

    // Преобразование списка DTO -> список CounterLog с установкой пользователя
    public List<CounterLog> fromDtos(List<CounterLogChangeDTO> dtos, Principal principal) {
        User user = principal != null ?
                userRepository.findByUsername(principal.getName()) :
                null;

        return dtos.stream()
                .map(dto -> {
                    CounterLog log = fromDto(dto);
                    log.setUser(user);
                    return log;
                })
                .collect(Collectors.toList());
    }
}
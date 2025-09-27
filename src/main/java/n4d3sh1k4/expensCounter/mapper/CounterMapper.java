package n4d3sh1k4.expensCounter.mapper;

import n4d3sh1k4.expensCounter.dto.CounterDTO;
import n4d3sh1k4.expensCounter.model.User;
import n4d3sh1k4.expensCounter.model.counter.Counter;
import n4d3sh1k4.expensCounter.repository.UserRepository;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.stream.Collectors;

@Component
public class CounterMapper {

    @Autowired
    private UserRepository userRepository;

    // Преобразование Counter → CounterDTO
    public CounterDTO toDto(Counter counter) {
        if (counter == null) {
            return null;
        }

        CounterDTO dto = new CounterDTO();
        dto.setId(counter.getId());
        dto.setName(counter.getName());
        dto.setValue(counter.getValue());
        // Если в CounterDTO нужно добавить user, можно добавить:
        // dto.setUserId(counter.getUser() != null ? counter.getUser().getId() : null);

        return dto;
    }

    // Преобразование списка Counter → список CounterDTO
    public List<CounterDTO> toDtos(List<Counter> counters) {
        return counters.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    // Преобразование CounterDTO → Counter (без пользователя)
    public Counter fromDto(CounterDTO dto) {
        if (dto == null) {
            return null;
        }

        Counter counter = new Counter();
        counter.setId(dto.getId());
        counter.setName(dto.getName());
        counter.setValue(dto.getValue());
        // Пользователь устанавливается отдельно в контроллере

        return counter;
    }

    // Преобразование списка DTO → список Counter с установкой пользователя
    public List<Counter> fromDtos(List<CounterDTO> dtos, Principal principal) {
        User user = principal != null ?
            userRepository.findByUsername(principal.getName()) :
            null;

        return dtos.stream()
                .map(dto -> {
                    Counter counter = fromDto(dto);
                    counter.setUser(user);
                    return counter;
                })
                .collect(Collectors.toList());
    }
}

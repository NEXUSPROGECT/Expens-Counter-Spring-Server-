package n4d3sh1k4.expensCounter.service;

import jakarta.persistence.EntityNotFoundException;
import n4d3sh1k4.expensCounter.model.User;
import n4d3sh1k4.expensCounter.model.counter.Counter;
import n4d3sh1k4.expensCounter.repository.counterLogRepo.CounterLogRepository;
import n4d3sh1k4.expensCounter.repository.CounterRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CounterService {
    @Autowired
    private CounterRepository counterRepository;

    @Autowired
    private CounterLogRepository counterLogRepository;

    public List<Counter> getCountersByUserId(UUID userId) {
        return counterRepository.findByUserId(userId);
    }

    public void saveCounters(List<Counter> counters) {
        counterRepository.saveAll(counters);
    }

    public void saveCounterAfterLog(UUID counterId) {
    Counter counter = counterRepository.findById(counterId)
        .orElseThrow(() -> new EntityNotFoundException("Counter not found with id: " + counterId));
    counter.setValue(counterLogRepository.sumByCounterId(counterId));
    counterRepository.save(counter);
}

    public void createCounter(Counter counter) {
        if (counterRepository.existsById(counter.getId())) {
            throw new IllegalStateException("Счетчик с таким ID уже существует");
        }

        try {
            ClassPathResource imgFile = new ClassPathResource("stockImages/stockCounter.png");
            byte[] imageBytes = Files.readAllBytes(imgFile.getFile().toPath());
            counter.setImage(imageBytes);
        } catch (IOException e) {
            e.printStackTrace();
            counter.setImage(null);
        }
        counter.setValue(0);
        counterRepository.save(counter);
    }

    public void saveCounter(Counter counter, User user) {
        Optional<Counter> opt = counterRepository.findById(counter.getId());
        if (opt.isEmpty()) {
            return;
        }
        if (!counter.getUser().equals(user)) {
            return;
        }
        counterRepository.save(counter);
    }

    public void deleteCounter(UUID id, User user) {
        Optional<Counter> optionalCounter = counterRepository.findById(id);
        if (optionalCounter.isEmpty()) {
            return;
        }
        Counter counter = optionalCounter.get();
        if (!counter.getUser().equals(user)) {
            return;
        }
        counterRepository.delete(counter);
    }

    public void saveImage(UUID id, MultipartFile file) throws IOException {
    Counter counter = counterRepository.findById(id).orElse(null);
    if (counter != null) {
        BufferedImage originalImage = ImageIO.read(file.getInputStream());

        if (originalImage == null) {
            throw new IOException("Не удалось прочитать изображение");
        }

        BufferedImage resizedImage = new BufferedImage(32, 32, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = resizedImage.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g.drawImage(originalImage, 0, 0, 32, 32, null);
        g.dispose();

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(resizedImage, "png", baos);
        byte[] imageBytes = baos.toByteArray();

        counter.setImage(imageBytes);
        counterRepository.save(counter);
    }
}

    public byte[] getImage(UUID id) {
        Counter counter = counterRepository.findById(id).orElse(null);
        if (counter != null) {
            return counter.getImage();
        }
        return null;
    }
}
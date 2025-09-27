package n4d3sh1k4.expensCounter.controller.counter;

import n4d3sh1k4.expensCounter.service.CounterService;

import org.apache.tika.Tika;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

import java.io.IOException;
import java.util.UUID;

@RestController
@RequestMapping("/api-v1/counters/{counterId}/image")
public class ImageController {

    @Autowired
    CounterService counterService;

    @PostMapping
    public ResponseEntity<?> uploadImage(@PathVariable UUID counterId, @RequestParam("file") MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        List<String> allowedTypes = List.of("image/jpeg", "image/png", "image/gif");
        Tika tika = new Tika();
        String detectedType = tika.detect(file.getInputStream());
        if (!allowedTypes.contains(detectedType)) {
            return ResponseEntity.status(HttpStatus.UNSUPPORTED_MEDIA_TYPE).build();
        }
        counterService.saveImage(counterId, file);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<byte[]> getImage(@PathVariable UUID counterId) {
        byte[] image = counterService.getImage(counterId);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.IMAGE_JPEG);
        return new ResponseEntity<>(image, headers, HttpStatus.OK);
    }
}
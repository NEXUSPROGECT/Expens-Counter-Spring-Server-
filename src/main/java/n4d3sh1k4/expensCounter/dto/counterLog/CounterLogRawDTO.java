package n4d3sh1k4.expensCounter.dto.counterLog;

import lombok.Getter;
import lombok.Setter;

import java.nio.ByteBuffer;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
public class CounterLogRawDTO {
    private final UUID id;
    private final UUID counterId;
    private final float changeAmount;
    private final Instant changedAtUtc;
    private final String timezone;
    private final String description;

    public CounterLogRawDTO(
        byte[] id,
        byte[] counterId,
        float changeAmount,
        Timestamp changedAtUtc,
        String timezone,
        String description
    ) {
        this.id = UUIDFromBytes(id);
        this.counterId = UUIDFromBytes(counterId);
        this.changeAmount = changeAmount;
        this.changedAtUtc = changedAtUtc.toInstant();
        this.timezone = timezone;
        this.description = description;
    }

    private UUID UUIDFromBytes(byte[] bytes) {
        if (bytes == null || bytes.length != 16) return null;
        ByteBuffer bb = ByteBuffer.wrap(bytes);
        return new UUID(bb.getLong(), bb.getLong());
    }
}


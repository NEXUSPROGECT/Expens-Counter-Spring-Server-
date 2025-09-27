package n4d3sh1k4.expensCounter.repository.counterLogRepo;

import n4d3sh1k4.expensCounter.dto.counterLog.CounterLogChangeDTO;
import n4d3sh1k4.expensCounter.dto.counterLog.CounterLogRawDTO;
import n4d3sh1k4.expensCounter.model.counter.CounterLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface CounterLogRepository extends JpaRepository<CounterLog, UUID> {
    List<CounterLog> findByUserId(UUID userId);

    List<CounterLog> findByCounterId(UUID counterId);

    @Query("SELECT COALESCE(SUM(cl.changeAmount), 0) FROM CounterLog cl WHERE cl.counter.id = :counterId")
    float sumByCounterId(@Param("counterId") UUID counterId);

    @Query(value = """
                SELECT
                  cl.id,
                  cl.counter_id,
                  cl.change_amount,
                  cl.changed_at_utc,
                  cl.timezone,
                  cl.description
                FROM counter_log cl
                JOIN (
                  SELECT
                    CONVERT_TZ(
                      CASE :period
                        WHEN 'DAY' THEN DATE(CONVERT_TZ(NOW(), 'UTC', :tz))
                        WHEN 'WEEK' THEN DATE_SUB(DATE(CONVERT_TZ(NOW(), 'UTC', :tz)), INTERVAL WEEKDAY(CONVERT_TZ(NOW(), 'UTC', :tz)) DAY)
                        WHEN 'MONTH' THEN DATE_SUB(DATE(CONVERT_TZ(NOW(), 'UTC', :tz)), INTERVAL DAYOFMONTH(CONVERT_TZ(NOW(), 'UTC', :tz)) - 1 DAY)
                        WHEN 'YEAR' THEN MAKEDATE(YEAR(CONVERT_TZ(NOW(), 'UTC', :tz)), 1)
                        ELSE NULL
                      END,
                      :tz, 'UTC'
                    ) AS start_utc,
                    CONVERT_TZ(NOW(), 'UTC', :tz) AS now_local_utc
                ) bounds
                WHERE cl.counter_id = UNHEX(REPLACE(:uuid, '-', ''))
                  AND cl.changed_at_utc BETWEEN bounds.start_utc AND bounds.now_local_utc
                ORDER BY cl.changed_at_utc
            """, nativeQuery = true)
    List<CounterLogRawDTO> findCounterLogsForPeriod(
            @Param("uuid") String uuid,
            @Param("period") String period,
            @Param("tz") String tz
    );
}

package kayros.planner.DTOS.Request;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.time.LocalTime;

public record ScheduleBlockRequestDTO(@NotBlank @Size(max = 100) String title,
                                      @NotNull Long spaceId,
                                      @NotNull Long categoryId,
                                      @NotNull @JsonFormat(pattern = "HH:mm") LocalTime startTime,
                                      @NotNull @JsonFormat(pattern = "HH:mm") LocalTime endTime,
                                      @Min(0) @Max(6) Integer weekday,      // 0 = lunes ... 6 = domingo
                                      LocalDate blockDate,                  // solo si es de fecha única
                                      @Size(max = 500) String note) {
}

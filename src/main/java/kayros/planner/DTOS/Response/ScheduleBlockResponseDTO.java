package kayros.planner.DTOS.Response;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;
import java.time.LocalTime;

public record ScheduleBlockResponseDTO(
        Long id,
        String title,
        Integer weekday,
        LocalDate blockDate,
        @JsonFormat(pattern = "HH:mm") LocalTime startTime,
        @JsonFormat(pattern = "HH:mm") LocalTime endTime,
        String note,
        CategoryResponseDTO category
){
}

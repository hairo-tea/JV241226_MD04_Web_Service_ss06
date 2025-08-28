package ra.session06.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ShowTimeDTO {
    private Long movieId;
    private Long screenRoomId;
    private LocalDateTime showTime;
}

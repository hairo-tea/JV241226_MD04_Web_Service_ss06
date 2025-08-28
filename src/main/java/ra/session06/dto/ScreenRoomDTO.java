package ra.session06.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ScreenRoomDTO {
    private String name;
    private Integer capacity;
    private String type;
    private Long cinemaId;
}

package ra.session06.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class TicketDTO {
    private Long username;
    private String phoneNumber;
    private Long showTimeId;
    private String seatNumber;
}

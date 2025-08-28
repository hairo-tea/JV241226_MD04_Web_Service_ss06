package ra.session06.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ScreenRoom {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Integer capacity;
    private String type;
    @ManyToOne
    @JoinColumn(name = "cinema_id")
    private Cinema cinema;

    //id (Long): mã phòng chiếu.
    //name (String): tên phòng chiếu.
    //capacity (Integer): sức chứa (số ghế) của phòng chiếu.
    //type (String): loại phòng chiếu (ví dụ: 2D, 3D).
    //cinema (Cinema) : rạp chiếu .
}

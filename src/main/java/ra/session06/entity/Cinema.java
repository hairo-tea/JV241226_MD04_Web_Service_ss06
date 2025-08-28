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
public class Cinema {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "cinema_name")
    private String cinemaName;
    private String location;
    private Integer capacity;

    //Tạo một class Cinema với các thuộc tính:
    //id (Long): mã rạp chiếu.
    //name (String): tên rạp chiếu.
    //location (String): địa chỉ rạp chiếu.
    //capacity (Integer): sức chứa.
}

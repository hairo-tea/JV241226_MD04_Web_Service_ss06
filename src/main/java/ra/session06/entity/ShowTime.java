package ra.session06.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ShowTime {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "movie_id")
    private Movie movie;
    @ManyToOne
    @JoinColumn(name = "screenRoom_id")
    private ScreenRoom screenRoom;
    private LocalDateTime showTime;
    //id (Long): mã suất chiếu.
    //movie (Movie): mã phim liên kết.
    //screenRoom (ScreenRoom): phòng chiếu liên kết.
    //showtime (LocalDateTime): thời gian suất chiếu.
}

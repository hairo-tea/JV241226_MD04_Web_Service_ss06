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
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "movie_id")
    private Movie movie;
    private String username;
    private Integer rating;
    private String comment;
    //id (Long): mã đánh giá.
    //movie (Moive):  phim liên kết.
    //username (String): tên người dùng .
    //rating (Integer): điểm đánh giá.
    //comment (String): bình luận.
}

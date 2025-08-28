package ra.session06.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.session06.entity.Review;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    //Lấy dnah sách đánh giá theo movieId
    List<Review> findByMovieId(long movieId);
}

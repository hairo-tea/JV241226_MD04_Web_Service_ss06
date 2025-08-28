package ra.session06.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.session06.dto.ReviewDTO;
import ra.session06.entity.Movie;
import ra.session06.entity.Review;
import ra.session06.repository.ReviewRepository;

import java.util.List;

@Service
public class ReviewService {
    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private MovieService movieService;
    //Lấy danh sách tất cả đánh giá.
    public List<Review> findAll() {
        return reviewRepository.findAll();
    }
    //Lấy về danh sách đánh giá theo mã phim.
    public List<Review> findByMovieId(long movieId) {
        return reviewRepository.findByMovieId(movieId);
    }
    //Thêm đánh giá mới.
    public Review addReview(ReviewDTO reviewDTO) {
        Movie movie = movieService.getMovieById(reviewDTO.getMovieId());
        Review review = new Review();
        review.setMovie(movie);
        review.setUsername(reviewDTO.getUsername());
        review.setRating(reviewDTO.getRating());
        review.setComment(reviewDTO.getComment());
        return reviewRepository.save(review);
    }
    //Xóa đánh giá theo id.
    public boolean deleteReview(long id) {
        Review review = reviewRepository.findById(id).orElse(null);
        if (review != null) {
            reviewRepository.delete(review);
            return true;
        }
        return false;
    }
}

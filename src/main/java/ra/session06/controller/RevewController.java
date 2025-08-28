package ra.session06.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.session06.dto.ReviewDTO;
import ra.session06.entity.Review;
import ra.session06.service.ReviewService;

import java.util.List;

@RestController
@RequestMapping("/reviews")
public class RevewController {
    @Autowired
    private ReviewService reviewService;

    //GET /reviews: Lấy danh sách đánh giá.
    @GetMapping
    public ResponseEntity<List<Review>> getAllReviews() {
        return new ResponseEntity<>(reviewService.findAll(), HttpStatus.OK);
    }
    //POST /reviews/add: Thêm đánh giá mới.
    @PostMapping("/add")
    public ResponseEntity<?> addReview(@RequestBody ReviewDTO reviewDTO) {
        return new ResponseEntity<>(reviewService.addReview(reviewDTO), HttpStatus.CREATED);
    }
    //GET /reviews/findAllByMovieId/{id}: Lấy về danh sách đánh giá theo mã phim .
    @GetMapping("/findAllByMovieId/{id}")
    public ResponseEntity<List<Review>> getAllReviewsByMovieId(@PathVariable long id) {
        return new ResponseEntity<>(reviewService.findByMovieId(id), HttpStatus.OK);
    }
    //DELETE /reviews/delete/{id}: Xóa đánh giá.
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteReview(@PathVariable long id) {
        return new ResponseEntity<>(reviewService.deleteReview(id), HttpStatus.NO_CONTENT);
    }
}

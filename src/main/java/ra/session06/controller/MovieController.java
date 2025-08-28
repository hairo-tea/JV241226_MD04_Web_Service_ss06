package ra.session06.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.session06.entity.Movie;
import ra.session06.service.MovieService;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {
    @Autowired
    private MovieService movieService;

    //GET /movies: Lấy danh sách phim.
    @GetMapping
    public ResponseEntity<List<Movie>> getAllMovies() {
        return new ResponseEntity<>(movieService.getAllMovies(), HttpStatus.OK);
    }

    //POST /movies/add: Thêm phim mới.
    @PostMapping("/add")
    public ResponseEntity<?> addMovie(@RequestBody Movie movie) {
        return new ResponseEntity<>(movieService.addMovie(movie), HttpStatus.CREATED);
    }

    //PUT /movies/edit/{id}: Cập nhật thông tin phim.
    @PutMapping("/edit/{id}")
    public ResponseEntity<?> editMovie(@PathVariable long id, @RequestBody Movie movie) {
        return new ResponseEntity<>(movieService.updateMovie(id, movie), HttpStatus.OK);
    }

    //DELETE /movies/delete/{id}: Xóa phim.
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMovie(@PathVariable long id) {
        return new ResponseEntity<>(movieService.deleteMovie(id), HttpStatus.NO_CONTENT);
    }
}

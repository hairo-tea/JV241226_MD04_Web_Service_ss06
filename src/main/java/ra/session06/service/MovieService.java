package ra.session06.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.session06.entity.Movie;
import ra.session06.repository.MovieRepository;

import java.util.List;

@Service
public class MovieService {
    @Autowired
    private MovieRepository movieRepository;

    //Lấy danh sách tất cả các bộ phim.
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    //Tìm kiếm phim theo id.
    public Movie getMovieById(long id) {
        return movieRepository.findById(id).orElseThrow(() -> new RuntimeException("Movie not found"));
    }

    //Thêm phim mới vào cơ sở dữ liệu.
    public Movie addMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    //Cập nhật thông tin phim đã tồn tại.
    public Movie updateMovie(long id, Movie movie) {
        Movie movieUpdate = getMovieById(id);
        if (movieUpdate != null) {
            movieUpdate.setTitle(movie.getTitle());
            movieUpdate.setDescription(movie.getDescription());
            movieUpdate.setDuration(movie.getDuration());
            return movieRepository.save(movieUpdate);
        }
        return null;
    }
    //Xóa phim theo id.
    public boolean deleteMovie(long id) {
        Movie movie = getMovieById(id);
        if (movie != null) {
            try {
                movieRepository.delete(movie);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        } else {
            return false;
        }
    }
}

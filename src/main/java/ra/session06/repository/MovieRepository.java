package ra.session06.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.session06.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    Movie getMovieById(long id);
}

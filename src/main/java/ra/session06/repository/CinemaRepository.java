package ra.session06.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.session06.entity.Cinema;

public interface CinemaRepository extends JpaRepository<Cinema, Long> {
}

package ra.session06.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.session06.entity.ShowTime;

public interface ShowTimeRepository extends JpaRepository<ShowTime, Long> {
}

package ra.session06.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.session06.entity.Ticket;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, String> {
    //Lấy danh sách vé theo suất chiếu
    List<Ticket> findByShowTimeId(long showtimeId);
}

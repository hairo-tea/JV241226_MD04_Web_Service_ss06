package ra.session06.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.session06.entity.Cinema;
import ra.session06.repository.CinemaRepository;

import java.util.List;

@Service
public class CinemaService {
    @Autowired
    private CinemaRepository cinemaRepository;

    //Lấy danh sách tất cả các rạp chiếu.
    public List<Cinema> getAllCinema() {
        return cinemaRepository.findAll();
    }

    //Tìm kiếm rạp theo id.
    public Cinema getCinemaById(long id) {
        return cinemaRepository.findById(id).orElseThrow(() -> new RuntimeException("Cinema not found"));
    }

    //Thêm rạp mới.
    public Cinema createCinema(Cinema cinema) {
        return cinemaRepository.save(cinema);
    }

    //Cập nhật thông tin rạp.
    public Cinema updateCinema(long id, Cinema cinema) {
        Cinema oldCinema = getCinemaById(id);
        if (oldCinema != null) {
            oldCinema.setCinemaName(cinema.getCinemaName());
            oldCinema.setLocation(cinema.getLocation());
            oldCinema.setCapacity(cinema.getCapacity());
            return cinemaRepository.save(oldCinema);
        }
        return null;
    }

    //Xóa rạp theo id.
    public boolean deleteCinema(long id) {
        Cinema cinema = getCinemaById(id);
        try {
            cinemaRepository.delete(cinema);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}

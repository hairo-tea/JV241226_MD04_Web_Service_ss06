package ra.session06.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.session06.dto.ShowTimeDTO;
import ra.session06.entity.Movie;
import ra.session06.entity.ScreenRoom;
import ra.session06.entity.ShowTime;
import ra.session06.repository.ShowTimeRepository;

import java.util.List;

@Service
public class ShowTimeService {
    @Autowired
    private ShowTimeRepository showTimeRepository;

    @Autowired
    private ScreenRoomService screenRoomService;

    @Autowired
    private MovieService movieService;


    //Lấy danh sách tất cả các suất chiếu.
    public List<ShowTime> getAllShowTimes() {
        return showTimeRepository.findAll();
    }

    //Tìm kiếm suất chiếu theo id.
    public ShowTime getShowTimeById(long id) {
        return showTimeRepository.findById(id).orElseThrow(() -> new RuntimeException("Show time not found"));
    }

    //Thêm suất chiếu mới.
    public ShowTime addNewShowTime(ShowTimeDTO dto) {
        Movie movie = movieService.getMovieById(dto.getMovieId());
        ScreenRoom screenRoom = screenRoomService.getScreenRoomById(dto.getScreenRoomId());

        ShowTime showTime = new ShowTime();
        showTime.setMovie(movie);
        showTime.setScreenRoom(screenRoom);
        showTime.setShowTime(dto.getShowTime());

        return showTimeRepository.save(showTime);

    }

    //Cập nhật thông tin suất chiếu.
    public ShowTime updateShowTime(Long id, ShowTimeDTO dto) {
        Movie movie = movieService.getMovieById(dto.getMovieId());
        ScreenRoom screenRoom = screenRoomService.getScreenRoomById(dto.getScreenRoomId());

        ShowTime update = getShowTimeById(id);
        update.setMovie(movie);
        update.setScreenRoom(screenRoom);
        update.setShowTime(dto.getShowTime());
        return showTimeRepository.save(update);
    }

    //Xóa suất chiếu theo id.
    public boolean deleteShoTime(long id) {
        ShowTime showTime = getShowTimeById(id);
        if (showTime != null) {
            showTimeRepository.deleteById(id);
            return true;
        }
        return false;
    }
}

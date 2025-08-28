package ra.session06.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.session06.dto.ScreenRoomDTO;
import ra.session06.entity.Cinema;
import ra.session06.entity.ScreenRoom;
import ra.session06.repository.CinemaRepository;
import ra.session06.repository.ScreenRoomRepository;

import java.util.List;

@Service
public class ScreenRoomService {
    @Autowired
    private ScreenRoomRepository screenRoomRepository;

    @Autowired
    private CinemaRepository cinemaRepository;


    //Lấy danh sách tất cả các phòng chiếu.
    public List<ScreenRoom> getScreenRooms() {
        return screenRoomRepository.findAll();
    }
    //Tìm kiếm phòng chiếu theo id.
    public ScreenRoom getScreenRoomById(long id) {
        return screenRoomRepository.findById(id).orElseThrow(()-> new RuntimeException("No ScreenRoom found with id: " + id));
    }
    //Thêm phòng chiếu mới vào cơ sở dữ liệu.
    public ScreenRoom saveScreenRoom(ScreenRoomDTO screenRoomDTO) {
        Cinema cinema = cinemaRepository.findById(screenRoomDTO.getCinemaId()).orElseThrow(()->new RuntimeException("No Cinema found with id: " + screenRoomDTO.getCinemaId()));

        ScreenRoom screenRoom = new ScreenRoom();
        screenRoom.setName(screenRoomDTO.getName());
        screenRoom.setCapacity(screenRoomDTO.getCapacity());
        screenRoom.setType(screenRoomDTO.getType());
        screenRoom.setCinema(cinema);

        return screenRoomRepository.save(screenRoom);
    }
    //Cập nhật thông tin phòng chiếu đã tồn tại.
    public ScreenRoom updateScreenRoom(ScreenRoomDTO dto, long id) {
        Cinema cinema = cinemaRepository.findById(dto.getCinemaId()).orElseThrow(()->new RuntimeException("No Cinema found with id: " + dto.getCinemaId()));
        ScreenRoom oldScreenRoom = getScreenRoomById(id);
        if (oldScreenRoom != null) {
            oldScreenRoom.setName(dto.getName());
            oldScreenRoom.setCapacity(dto.getCapacity());
            oldScreenRoom.setType(dto.getType());
            oldScreenRoom.setCinema(cinema);
            return screenRoomRepository.save(oldScreenRoom);
        }
        return null;
    }
    //Xóa phòng chiếu theo id.
    public boolean deleteScreenRoom(long id) {
        ScreenRoom screenRoom = getScreenRoomById(id);
        if (screenRoom != null) {
            screenRoomRepository.delete(screenRoom);
            return true;
        }
        return false;
    }

}

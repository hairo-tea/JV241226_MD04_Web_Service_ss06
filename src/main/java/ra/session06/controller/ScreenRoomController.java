package ra.session06.controller;

import jakarta.persistence.GeneratedValue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.session06.dto.ScreenRoomDTO;
import ra.session06.entity.Cinema;
import ra.session06.entity.ScreenRoom;
import ra.session06.service.CinemaService;
import ra.session06.service.ScreenRoomService;


import java.util.List;

@RestController
@RequestMapping("/screenRooms")
public class ScreenRoomController {
    @Autowired
    private ScreenRoomService screenRoomService;

    @Autowired
    private CinemaService cinemaService;

    //GET /screenRooms: Lấy danh sách phòng chiếu.
    @GetMapping
    public ResponseEntity<List<ScreenRoom>> findAll() {
        return new ResponseEntity<>(screenRoomService.getScreenRooms(), HttpStatus.OK);
    }

    //POST /screenRooms/add: Thêm phòng chiếu mới.
    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody ScreenRoomDTO screenRoomDTO) {
        return new ResponseEntity<>(screenRoomService.saveScreenRoom(screenRoomDTO), HttpStatus.CREATED);
    }

    //PUT /screenRooms/edit/{id}: Cập nhật thông tin phòng chiếu.
    @PutMapping("/edit/{id}")
    public ResponseEntity<?> edit(@PathVariable long id, @RequestBody ScreenRoomDTO screenRoomDTO) {
        return new ResponseEntity<>(screenRoomService.updateScreenRoom(screenRoomDTO, id), HttpStatus.OK);
    }
    //DELETE /screenRooms/delete/{id}: Xóa phòng chiếu.
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable long id) {
        return new ResponseEntity<>(screenRoomService.deleteScreenRoom(id), HttpStatus.NO_CONTENT);
    }

}

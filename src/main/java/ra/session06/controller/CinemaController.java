package ra.session06.controller;

import jakarta.persistence.GeneratedValue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.session06.entity.Cinema;
import ra.session06.service.CinemaService;

import java.util.List;

@RestController
@RequestMapping("/cinemas")
public class CinemaController {
    @Autowired
    private CinemaService cinemaService;

    //GET /cinemas: Lấy danh sách rạp.
    @GetMapping
    public ResponseEntity<List<Cinema>> getAllCinemas() {
        return new ResponseEntity<>(cinemaService.getAllCinema(), HttpStatus.OK);
    }
    //POST /cinemas/add: Thêm rạp mới.
    @PostMapping("/add")
    public ResponseEntity<?> addCinema(@RequestBody Cinema cinema) {
        return new ResponseEntity<>(cinemaService.createCinema(cinema), HttpStatus.CREATED);
    }
    //PUT /cinemas/edit/{id}: Cập nhật thông tin rạp.
    @PutMapping("/edit/{id}")
    public ResponseEntity<?> editCinema(@RequestBody Cinema cinema, @PathVariable long id) {
        return new ResponseEntity<>(cinemaService.updateCinema(id, cinema), HttpStatus.OK);
    }
    //DELETE /cinemas/delete/{id}: Xóa rạp theo id.
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCinema(@PathVariable long id) {
        return new ResponseEntity<>(cinemaService.deleteCinema(id), HttpStatus.NO_CONTENT);
    }
}

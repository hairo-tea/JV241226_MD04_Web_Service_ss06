package ra.session06.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.session06.dto.ShowTimeDTO;
import ra.session06.entity.ShowTime;
import ra.session06.service.ShowTimeService;

import java.util.List;

@RestController
@RequestMapping("showtimes")
public class ShowTimeController {
    @Autowired
    private ShowTimeService service;
    //GET /showtimes: Lấy danh sách suất chiếu.
    @GetMapping
    public ResponseEntity<List<ShowTime>> getAllShowTimes() {
        return new ResponseEntity<>(service.getAllShowTimes(), HttpStatus.OK);
    }
    //POST /showtimes/add: Thêm suất chiếu mới.
    @PostMapping("/add")
    public ResponseEntity<?> createShowTime(@RequestBody ShowTimeDTO dto){
        return new ResponseEntity<>(service.addNewShowTime(dto), HttpStatus.CREATED);
    }
    //PUT /showtimes/edit/{id}: Cập nhật thông tin suất chiếu.
    @PutMapping("/edit/{id}")
    public  ResponseEntity<?> updateShowTime(@PathVariable Long id, @RequestBody ShowTimeDTO dto){
        return new ResponseEntity<>(service.updateShowTime(id, dto), HttpStatus.OK);
    }
    //DELETE /showtimes/delete/{id}: Xóa suất chiếu.
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteShowTime(@PathVariable Long id){
        return new ResponseEntity<>(service.deleteShoTime(id), HttpStatus.NO_CONTENT);
    }
}

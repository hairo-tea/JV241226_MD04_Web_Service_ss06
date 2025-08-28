package ra.session06.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.session06.dto.TicketDTO;
import ra.session06.entity.Ticket;
import ra.session06.repository.TicketRepository;
import ra.session06.service.TicketService;

import java.util.List;

@RestController
@RequestMapping("tickets")
public class TicketController {
    @Autowired
    private TicketService ticketService;

    //GET /tickets: Lấy danh sách vé.
    @GetMapping
    public ResponseEntity<List<Ticket>> findAll() {
        return new ResponseEntity<>(ticketService.getAllTickets(), HttpStatus.OK);
    }

    //POST /tickets/add: Thêm vé mới.
    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody TicketDTO dto) {
        return new ResponseEntity<>(ticketService.addTicket(dto), HttpStatus.CREATED);
    }

    //GET /tickets/findAllByShowtime/{id}: Lấy về danh sách vé theo suất chiếu .
    @GetMapping("/findAllByShowtime/{id}")
    public ResponseEntity<List<Ticket>> getTicketByShowTimeId(@PathVariable long id) {
        return new ResponseEntity<>(ticketService.getTicketByShowTime(id), HttpStatus.OK);
    }
    //GET /tickets/searchById : Tìm kiếm vé theo id .
    @GetMapping("/searchById")
    public ResponseEntity<?> getTicketByTicketId(@RequestParam("id") String id) {
       return new ResponseEntity<>(ticketService.findTicketById(id), HttpStatus.OK);
    }
}

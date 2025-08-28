package ra.session06.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.session06.dto.TicketDTO;
import ra.session06.entity.ShowTime;
import ra.session06.entity.Ticket;
import ra.session06.repository.TicketRepository;
import ra.session06.util.TicketUtil;

import java.util.List;

@Service
public class TicketService {
    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private ShowTimeService showTimeService;

    //mã vé sinh tự động và  kiểm tra sự tồn tại của mã vé
    public String generateTicket() {
        String ticketCode;
        do {
            ticketCode = TicketUtil.generateTicket();
        } while (ticketRepository.existsById(ticketCode)); // ktra tồn tại
        return ticketCode;
    }

    //Lấy danh sách tất cả các vé.
    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    //Thêm vé mới.
    public Ticket addTicket(TicketDTO dto) {
        ShowTime showTime = showTimeService.getShowTimeById(dto.getShowTimeId());
        Ticket ticket = new Ticket();
        ticket.setId(TicketUtil.generateTicket());
        ticket.setUsername(dto.getUsername());
        ticket.setPhoneNumber(dto.getPhoneNumber());
        ticket.setShowTime(showTime);
        ticket.setSeatNumber(dto.getSeatNumber());
        return ticketRepository.save(ticket);
    }

    //Lấy danh sách vé theo suất chiếu
    public List<Ticket> getTicketByShowTime(long showtimeId) {
        return ticketRepository.findByShowTimeId(showtimeId);
    }

    //Tìm kiếm vé theo mã vé .
    public Ticket findTicketById(String id) {
        return ticketRepository.findById(id).orElse(null);
    }
}

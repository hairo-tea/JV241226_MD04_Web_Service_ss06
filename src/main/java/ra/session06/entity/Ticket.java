package ra.session06.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table (name = "tickets")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Ticket {
    @Id
    private String id;
    private Long username;
    @Column(name = "phone_number")
    private String phoneNumber;
    @ManyToOne
    @JoinColumn(name = "showtime_id")
    private ShowTime showTime;
    @Column(name = "seat_number")
    private String seatNumber;

    //id (String): mã vé là một chuỗi các ký tự không trùng lặp bao gồm 14 ký tự số
    // và chữ cái , sinh ra tự động , không nhập vào (viết phương thức tạo ra mã vé và kiểm tra mã vé đã tồn tại trong cơ sở dữ liệu chưa) . Ví dụ : 21082025AB5JX8
    //username (Long): tên người dùng liên kết.
    //phoneNumber (String): tên người dùng liên kết.
    //showtime (Showtime):  suất chiếu liên kết.
    //seatNumber (String): số ghế đã đặt (Ví dụ : A1 , B2…).
}

package ra.session06.util;


import java.util.Random;

public class TicketUtil {
    private static final String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final int length = 14;

    // Tạo mã vé ngẫu nhiên
    public static String generateTicket() {
        Random rand = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(rand.nextInt(chars.length())));
        }
        return sb.toString();
    }
}

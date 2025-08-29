package FplMarket.Utils;


import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Calendar;
import java.util.Locale;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */

/**
 *
 * @author Lenovo
 */
public class XDate {
    public static void main(String[] args) {
        
    }
    /**
     * @param args the command line arguments
     */
    
    // hàm lấy ngày hiện tại với định dạng năm: tháng: ngày
    public static LocalDate layNgay() {
        return LocalDate.now();
        }
    
    
    
    //hàm lấy giờ hiện tại
    public static String layGio() {
        LocalTime now = LocalTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        return now.format(formatter);
    }
    
    
    
    
    // hàm đổi từ SQL-LocalDate sang String
    public static String ngayThanhString(LocalDate inputDate) {
        // Định dạng đầu vào và đầu ra
        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");       
        // Định dạng ngày theo mẫu đầu ra
        return inputDate.format(outputFormatter);
    }
    
    // hàm đổi từ String sang LocalDate-SQL 
    public static LocalDate stringThanhNgay(String dateString) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        try {
            return LocalDate.parse(dateString, formatter);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format: " + e.getMessage());
            return null;
        }
    }
    
    
    
    
    
    // tạo mã chính tự động kết hợp với ngày giờ/ ngày
     public static String taoMa(String prefix, String inputDate, String inputTime) {
        // Định dạng đầu vào và đầu ra
        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate date = LocalDate.parse(inputDate, inputFormatter);      
        String day = String.format("%02d", date.getDayOfMonth()); // Ngày với 2 chữ số
        String month = String.format("%02d", date.getMonthValue()); // Tháng với 2 chữ số
        String year = String.format("%02d", date.getYear() % 100); // Hai số cuối của năm
        // Tạo mã kết hợp prefix với ngày, tháng và năm
        if(inputTime==null)
            return prefix + day + month + year;
        else{
            String time;
            time= inputTime.replace(":","").substring(0,4);
            return prefix + day + month + year + time;
        }
    }
    

    // Hàm chuyển đổi định dạng ngày giờ từ LocalDateTime qua String
    public static String ngayGioSangString(String inputDateTime) {
        // Định dạng chuỗi đầu vào thành LocalDateTime
        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");
        LocalDateTime dateTime = LocalDateTime.parse(inputDateTime, inputFormatter);

        // Định dạng ngày giờ đầu ra
        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        return dateTime.format(outputFormatter);
    }
    
    
    
//    định dạng tiền tệ
    public static String formatCurrency(float amount) {
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
        return numberFormat.format(amount);
    }

    public static String formatCurrencyDouble(double amount) {
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
        return numberFormat.format(amount);
    }
     
    public static LocalDateTime stringSangLocalDate(String dateString) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        try {
            // Nếu dateString không có thời gian, thêm vào thời gian mặc định là 00:00:00
            if (!dateString.contains(":")) {
                dateString += " 00:00";
            }
            return LocalDateTime.parse(dateString, formatter);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format: " + e.getMessage());
            return null;
        }
    }
    
    public static String localDateSangSQL(String inputDateTime) {
        // Định dạng chuỗi đầu vào thành LocalDateTime
        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");
        LocalDateTime dateTime = LocalDateTime.parse(inputDateTime, inputFormatter);

        // Định dạng ngày giờ đầu ra
        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return dateTime.format(outputFormatter);
    }
    
    

}

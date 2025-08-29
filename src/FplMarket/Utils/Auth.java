package FplMarket.Utils;

import FplMarket.Entity.NhanVien;
import FplMarket.Entity.TaiKhoan;



public class Auth {
    /**
     * Đối tượng này chứa thông tin người sử dụng sau khi đăng nhập
     */
    public static NhanVien user = null;
    public static TaiKhoan taiKhoan=null;
    /**
     * Xóa thông tin của người sử dụng khi có yêu cầu đăng xuất
     */
    public static void clear() {
        Auth.user = null;
    }
    /**
     * Kiểm tra xem đăng nhập hay chưa
     */
    public static boolean isLogin() {
        return Auth.user != null;
    }
     /**
     * Kiểm tra vai trò của nhân viên
     */
    public static String checkVaiTro(){
        return user.getVaiTro();
    }
}

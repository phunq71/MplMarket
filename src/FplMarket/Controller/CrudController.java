package FplMarket.Controller;


/* CrudController là interface gàng buộc các chức năng cần phải có trong project, nếu không có đủ các chức năng
  project sẽ báo lỗi.
*/
public interface CrudController {
    /**
     * Window.opened()
     */
    void initialize();
    // dùng để khởi tạo dao diện người dùng
    /*
     setTitle("My Swing Application");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Đặt JFrame ở giữa màn hình
    */
    /**
     * tblList.doubleClicked()
     */
    void edit();
    // Lấy phần tử được click trên table và set lên from. 
    /**
     * btnCreate.clicked()
     */
    void create();
    // Chức năng thêm phần tử
    /**
     * btnCreate.clicked()
     */
    void update();
    //Chức năng sửa phần tử
    /**
     * btnUpdate.clicked()
     */
    void delete();
    //Chức năng xóa phần tử
    /**
     * btnReset.clicked()
     */
    void reset();
    // Chức năng reset from
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package FplMarket.Ui;

import FplMarket.DAO.Impl.TaiKhoanDAOImpl;
import FplMarket.DAO.impl.NhanVienDAOImpl;
import FplMarket.Entity.NhanVien;
import FplMarket.Entity.TaiKhoan;
import FplMarket.Utils.Auth;
import FplMarket.Utils.MsgBox;
import FplMarket.Utils.XDate;
import FplMarket.Utils.XImage;
import java.awt.Image;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JLabel;

/**
 *
 * @author Admin
 */
public class CuaSoTaiKhoanCaNhanJPanel extends javax.swing.JPanel {

    public CuaSoTaiKhoanCaNhanJPanel() {
        initComponents();
        this.init();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jLabel1 = new javax.swing.JLabel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtMaNV = new javax.swing.JTextField();
        lblHinh = new javax.swing.JLabel();
        txtHoVaTen = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtNgaySinh = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtSDT = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtDiaChi = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        txtMaPin = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        txtVaiTro = new javax.swing.JTextField();
        rdoNam = new javax.swing.JRadioButton();
        rdoNu = new javax.swing.JRadioButton();
        btnSua = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        txtTenDangNhap = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        btnDoiMatKhau = new javax.swing.JButton();
        txtMKHienTai = new javax.swing.JPasswordField();
        txtMKMoi = new javax.swing.JPasswordField();
        txtXacNhanMK = new javax.swing.JPasswordField();

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 204));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Tài khoản cá nhân");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setText("Mã nhân viên:");

        txtMaNV.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        lblHinh.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 204)));
        lblHinh.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblHinhMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblHinhMouseEntered(evt);
            }
        });

        txtHoVaTen.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setText("Họ và tên:");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel4.setText("Ngày sinh:");

        txtNgaySinh.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel5.setText("Giới tính:");

        txtSDT.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel6.setText("SDT:");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel7.setText("Email:");

        txtEmail.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel8.setText("Địa chỉ:");

        txtDiaChi.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel9.setText("Mã pin chấm công:");

        txtMaPin.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel10.setText("Vai trò:");

        txtVaiTro.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        buttonGroup1.add(rdoNam);
        rdoNam.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        rdoNam.setText("Nam");

        buttonGroup1.add(rdoNu);
        rdoNu.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        rdoNu.setText("Nữ");

        btnSua.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnSua.setText("Sửa thông tin");
        btnSua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnSua))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(lblHinh, javax.swing.GroupLayout.PREFERRED_SIZE, 196, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7)
                            .addComponent(jLabel8)
                            .addComponent(jLabel9)
                            .addComponent(jLabel10))
                        .addGap(26, 26, 26)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtMaNV)
                            .addComponent(txtHoVaTen)
                            .addComponent(txtNgaySinh)
                            .addComponent(txtSDT)
                            .addComponent(txtEmail)
                            .addComponent(txtDiaChi)
                            .addComponent(txtMaPin)
                            .addComponent(txtVaiTro)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(rdoNam)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(rdoNu)
                                .addGap(0, 243, Short.MAX_VALUE)))))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(txtMaNV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(txtHoVaTen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(txtNgaySinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(rdoNam)
                            .addComponent(rdoNu))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(txtSDT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(txtDiaChi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel10)
                            .addComponent(txtVaiTro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9)
                            .addComponent(txtMaPin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(lblHinh, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                .addComponent(btnSua)
                .addContainerGap())
        );

        jTabbedPane1.addTab("Thông tin cá nhân", jPanel1);

        txtTenDangNhap.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel11.setText("Tên đăng nhập:");

        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel12.setText("Mật khẩu hiện tại:");

        jLabel13.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel13.setText("Mật khẩu mới:");

        jLabel14.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel14.setText("Xác nhận mật khẩu mới:");

        btnDoiMatKhau.setText("Đổi mật khẩu");
        btnDoiMatKhau.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDoiMatKhauActionPerformed(evt);
            }
        });

        txtMKHienTai.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtMKHienTai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtMKHienTaiActionPerformed(evt);
            }
        });

        txtMKMoi.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        txtXacNhanMK.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel12)
                            .addComponent(jLabel11)
                            .addComponent(jLabel13)
                            .addComponent(jLabel14))
                        .addGap(58, 58, 58)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtTenDangNhap)
                            .addComponent(txtMKHienTai, javax.swing.GroupLayout.DEFAULT_SIZE, 501, Short.MAX_VALUE)
                            .addComponent(txtMKMoi)
                            .addComponent(txtXacNhanMK)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnDoiMatKhau)))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(txtTenDangNhap, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(txtMKHienTai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel13)
                    .addComponent(txtMKMoi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(txtXacNhanMK, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(31, 31, 31)
                .addComponent(btnDoiMatKhau)
                .addContainerGap(225, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Mật khẩu", jPanel2);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTabbedPane1)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jTabbedPane1)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
            this.update();
    }//GEN-LAST:event_btnSuaActionPerformed

    private void lblHinhMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblHinhMouseClicked
//        String anh=chonAnh();
//        taiAnh(lblHinh, anh);
    }//GEN-LAST:event_lblHinhMouseClicked

    private void lblHinhMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblHinhMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_lblHinhMouseEntered

    private void txtMKHienTaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMKHienTaiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMKHienTaiActionPerformed

    private void btnDoiMatKhauActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDoiMatKhauActionPerformed
            
            this.doiMatKhau();
    }//GEN-LAST:event_btnDoiMatKhauActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDoiMatKhau;
    private javax.swing.JButton btnSua;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JLabel lblHinh;
    private javax.swing.JRadioButton rdoNam;
    private javax.swing.JRadioButton rdoNu;
    private javax.swing.JTextField txtDiaChi;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtHoVaTen;
    private javax.swing.JPasswordField txtMKHienTai;
    private javax.swing.JPasswordField txtMKMoi;
    private javax.swing.JTextField txtMaNV;
    private javax.swing.JTextField txtMaPin;
    private javax.swing.JTextField txtNgaySinh;
    private javax.swing.JTextField txtSDT;
    private javax.swing.JTextField txtTenDangNhap;
    private javax.swing.JTextField txtVaiTro;
    private javax.swing.JPasswordField txtXacNhanMK;
    // End of variables declaration//GEN-END:variables
    public void init(){
        lblHinh.setSize(300, 400);
        this.setFom();
        txtMaNV.setEditable(false);
        txtMaPin.setEditable(false);
        txtTenDangNhap.setEditable(false);
        txtVaiTro.setEditable(false);
        String anh=nv.getHinh();
        taiAnh(lblHinh, anh);
    }
    NhanVien nv= Auth.user;
    TaiKhoan tk=Auth.taiKhoan;
    private void setFom() {
        txtMaNV.setText(nv.getMaNV());
        txtHoVaTen.setText(nv.getHoVaTenLot()+' '+nv.getTenNV());
        txtNgaySinh.setText(XDate.ngayThanhString(nv.getNgaySinh()));
        if(nv.isGioiTinh()) rdoNam.setSelected(true);
        else rdoNu.setSelected(true);
        txtEmail.setText(nv.getEmail());
        txtDiaChi.setText(nv.getDiaChi());
        txtSDT.setText(nv.getSdt());
        txtVaiTro.setText(timVaiTro(nv));
        txtMaPin.setText(tk.getMaPinCC());
        String anh=nv.getHinh();
        taiAnh(lblHinh,anh);      

        txtTenDangNhap.setText(tk.getTenDangNhap());
    }
    NhanVienDAOImpl daoNV=new NhanVienDAOImpl();
    TaiKhoanDAOImpl daoTK= new TaiKhoanDAOImpl();
    public void update(){
        nv.setHoVaTenLot(tachHoTen(txtHoVaTen.getText())[0]);
        nv.setTenNV(tachHoTen(txtHoVaTen.getText())[1]);
        nv.setDiaChi(txtDiaChi.getText());
        nv.setGioiTinh(rdoNam.isSelected());
        nv.setSdt(txtSDT.getText());
        nv.setNgaySinh(XDate.stringThanhNgay(txtNgaySinh.getText()));
        nv.setHinh(lblHinh.getToolTipText());
        if(checkNull()==true){
                daoNV.update(nv);
                MsgBox.alert(null, "Sửa thành công!");
        }else{
                MsgBox.alert(this, "Sửa thất bại! Xin mời nhập lại!");
        }
    }
    public static String[] tachHoTen(String hoTen) {    //index 0: họ và tên lót
                                                                                        //index 1: tên
                                                                                            
        String[] result = new String[2];

        // Trim leading and trailing whitespace
        hoTen = hoTen.trim();
        
        // Find the last space in the string
        int lastSpaceIndex = hoTen.lastIndexOf(' ');
        
        if (lastSpaceIndex == -1) {
            // If there's no space, return the whole name as the first part and an empty string as the second part
            result[0] = hoTen;
            result[1] = "";
        } else {
            // Split the name into hoVaTenLot and ten
            String hoVaTenLot = hoTen.substring(0, lastSpaceIndex).trim();
            String ten = hoTen.substring(lastSpaceIndex + 1).trim();
            
            result[0] = hoVaTenLot;
            result[1] = ten;
        }
        
        return result;
    }
    String[] DS_VaiTro={"QuanLy","NhanVienKho","NVBanHang"};
    public String timVaiTro(NhanVien nv){
        if(nv.getVaiTro().equalsIgnoreCase(DS_VaiTro[0]))return "Quản lý";
        if(nv.getVaiTro().equalsIgnoreCase(DS_VaiTro[1])) return "Nhân viên kho";
        return "Nhân viên bán hàng";
    }
    int c=0;
public static String chonAnh() {
        JFileChooser fileChooser = new JFileChooser();
        int returnValue = fileChooser.showOpenDialog(null);
        if (returnValue == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            String fileName = selectedFile.getName();
            File destination = new File("src/FplMarket/ImgNhanVien/" + fileName);

            try {
                Files.copy(selectedFile.toPath(), destination.toPath(), StandardCopyOption.REPLACE_EXISTING);
                return fileName;
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return null;
    }
public static void taiAnh(JLabel lblHinh, String imageName) {
    // Set the tooltip text to the image name
    lblHinh.setToolTipText(imageName);

    // Load and resize the image
    ImageIcon icon = XImage.read("src/FplMarket/ImgNhanVien", imageName, 200, 240);

    // Set the icon to the label
    lblHinh.setIcon(icon);
}

    private void doiMatKhau() {
      String mkHienTai= new String(txtMKHienTai.getPassword());
      String mkMoi= new String(txtMKMoi.getPassword());
      String xacNhan=new String(txtXacNhanMK.getPassword());
      if(checkNullFormMK()==true){
        if(!mkHienTai.equals(tk.getMatKhau())){
            MsgBox.alert(null, "Sai mật khẩu hiện tại!");
        }else if(!mkMoi.equals(xacNhan)){
            MsgBox.alert(null, "Xác nhận mật khẩu thất bại!!");
        }else if(mkMoi.equals("")){
            MsgBox.alert(null, "Bạn chưa nhập mật khẩu mới");
            return;
        }else{
            try {
                tk.setMatKhau(xacNhan);
                daoTK.update(tk);
                MsgBox.alert(null, "Thành công!!!");
            } catch (Exception e) {
                MsgBox.alert(null, "Lỗi");
            }
        }
    }
    }
    
    
    public boolean checkNullFormMK(){
    String mkHT = txtMKHienTai.getText();
    if (mkHT == null || mkHT.trim().isEmpty()) {
        MsgBox.alert(this, "Hãy nhập mật khẩu hiện tại!");
        txtHoVaTen.requestFocus();
        return false;
    }
    String mkMoi = txtMKMoi.getText();
    if (mkMoi == null || mkMoi.trim().isEmpty()) {
        MsgBox.alert(this, "Hãy nhập mật khẩu mới!");
        txtHoVaTen.requestFocus();
        return false;
    }
         String xacNhanMK = txtXacNhanMK.getText();
    if (xacNhanMK == null || xacNhanMK.trim().isEmpty()) {
        MsgBox.alert(this, "Hãy nhập lại mật khẩu mới để xác nhận!");
        txtHoVaTen.requestFocus();
        return false;
    }
        return true;
    }
    
    
    
    public boolean checkNull() {
    
    String tenKH = txtHoVaTen.getText();
    if (tenKH == null || tenKH.trim().isEmpty()) {
        MsgBox.alert(this, "Tên không được để trống");
        txtHoVaTen.requestFocus();
        return false;
    }
    String diaChiKH = txtDiaChi.getText();
    if (diaChiKH == null || diaChiKH.trim().isEmpty()) {
        MsgBox.alert(this, "Địa chỉ không được để trống");
        txtDiaChi.requestFocus();
        return false;
    }
    String sdt = txtSDT.getText();
    if (sdt == null || sdt.trim().isEmpty()) {
        MsgBox.alert(this, "Số điện thoại không được để trống");
        txtSDT.requestFocus();
        return false;
    }

    if (!isValidPhoneNumber(sdt)) {
        MsgBox.alert(this, "Số điện thoại không đúng định dạng");
        txtSDT.requestFocus();
        return false;
    }

    String email = txtEmail.getText();
    if (email == null || email.trim().isEmpty()) {
        MsgBox.alert(this, "Địa chỉ email không được để trống");
        txtEmail.requestFocus();
        return false;
    }

    if (!isValidEmail(email)) {
        MsgBox.alert(this, "Địa chỉ email không đúng định dạng Ví dụ: example@gmail.com");
        txtEmail.requestFocus();
        return false;
    }
    
    String ngaySinh = txtNgaySinh.getText();
    if (ngaySinh == null || ngaySinh.trim().isEmpty()) {
        MsgBox.alert(this, "Ngày sinh không được để trống ");
        txtNgaySinh.requestFocus();
        return false;
    }
     if (!isValidNgaySinh(ngaySinh)) {
        MsgBox.alert(this, "Ngày sinh không đúng định dạng 'Ngày-Tháng-Năm'");
        txtNgaySinh.requestFocus();
        return false;
     }
    
    return true;
}


    public boolean isValidPhoneNumber(String phoneNumber) {
    String regex = "^(03|05|07|08|09)\\d{8}$";
    return phoneNumber.matches(regex);
}

    public boolean isValidEmail(String email) {
    String regex = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$";
    return email.matches(regex);
}
     public boolean isValidNgaySinh(String ngaySinh) {
        String regex = "^(0[1-9]|[12][0-9]|3[01])-(0[1-9]|1[0-2])-(\\d{4})$";
    return ngaySinh.matches(regex);
     }

}

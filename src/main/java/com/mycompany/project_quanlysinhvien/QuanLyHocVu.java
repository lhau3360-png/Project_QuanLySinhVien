/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.project_quanlysinhvien;

/**
 *
 * @author LENOVO
 */
import java.util.ArrayList;
import java.util.List;

public class QuanLyHocVu {
    
    private List<KetQuaHocTap> danhSachKetQua;
    private final String TEN_FILE = "ketquahoctap_data";
    
    // Các lớp Service và Manager mà QuanLyHocVu phụ thuộc (Dependency Injection)
    private XuLyDuLieu xuLyDuLieu;
    private DichVuTinhDiem dichVuTinhDiem;
    private QuanLyHocPhan quanLyHocPhan;
    private QuanLySinhVien quanLySinhVien; // Cần để cập nhật GPA vào hồ sơ SV

    // Constructor: Nhận tất cả các phụ thuộc cần thiết
    public QuanLyHocVu(XuLyDuLieu xuLyDuLieu, DichVuTinhDiem dichVuTinhDiem, 
                      QuanLyHocPhan quanLyHocPhan, QuanLySinhVien quanLySinhVien) {
        this.xuLyDuLieu = xuLyDuLieu;
        this.dichVuTinhDiem = dichVuTinhDiem;
        this.quanLyHocPhan = quanLyHocPhan;
        this.quanLySinhVien = quanLySinhVien;
        
        // Tải dữ liệu
        this.danhSachKetQua = (List<KetQuaHocTap>) xuLyDuLieu.docDuLieu(TEN_FILE, KetQuaHocTap.class);
        if (this.danhSachKetQua == null) {
            this.danhSachKetQua = new ArrayList<>();
        }
    }
    
    private void luuDuLieu() {
        xuLyDuLieu.luuDuLieu(danhSachKetQua, TEN_FILE);
    }

    // ---------------------- C R U D & LOGIC -----------------------
    
    /**
     * Thêm kết quả học tập mới (Nhập điểm).
     * @param ketQua KetQuaHocTap mới
     */
    public boolean nhapDiem(KetQuaHocTap ketQua) {
        // TÍNH TOÁN ĐIỂM SỐ VÀ CẬP NHẬT
        // 1. Tính điểm hệ 4
        ketQua.setDiemHe4(dichVuTinhDiem.quyDoiThang4(ketQua.getDiemHe10()));
        
        danhSachKetQua.add(ketQua);
        luuDuLieu();
        
        // 2. Cập nhật GPA Tích lũy vào hồ sơ SinhVien
        return capNhatGPATichLuy(ketQua.getMaSinhVien());
    }
    
    /**
     * Lấy bảng điểm toàn khóa của một sinh viên.
     */
    public List<KetQuaHocTap> layBangDiemToanKhoa(String maSV) {
        List<KetQuaHocTap> bangDiem = new ArrayList<>();
        for (KetQuaHocTap kq : danhSachKetQua) {
            if (kq.getMaSinhVien().equalsIgnoreCase(maSV)) {
                bangDiem.add(kq);
            }
        }
        return bangDiem;
    }
    
    /**
     * Phương thức xử lý logic nghiệp vụ: Tính toán lại GPA Tích lũy và lưu vào hồ sơ SV.
     * @param maSV Mã SV cần cập nhật
     * @return true nếu cập nhật thành công
     */
    public boolean capNhatGPATichLuy(String maSV) {
        // 1. Lấy tất cả kết quả học tập của SV đó
        List<KetQuaHocTap> bangDiem = layBangDiemToanKhoa(maSV);
        
        // 2. Gọi dịch vụ tính toán GPA
        double gpaMoi = dichVuTinhDiem.tinhGPATichLuy(bangDiem, quanLyHocPhan);
        
        // 3. Tìm đối tượng SinhVien và cập nhật hồ sơ
        SinhVien sv = quanLySinhVien.timKiemTheoMa(maSV);
        if (sv != null) {
            sv.setDiemTBTL(gpaMoi);
            // Cần cập nhật cả tổng tín chỉ tích lũy (Có thể gọi thêm method từ DichVuTinhDiem)
            
            // Lưu lại hồ sơ SinhVien đã được cập nhật
            // Đây là bước phức tạp, cần gọi lại phương thức sửa của QuanLySinhVien
            return quanLySinhVien.sua(maSV, sv); 
        }
        return false;
    }
    
    // ... (Các phương thức khác: suaDiem, xoaDiem) ...
}

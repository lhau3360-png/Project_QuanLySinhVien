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

public class QuanLyRenLuyen {
    
    private List<DiemRenLuyen> danhSachDiemRL;
    private List<HoatDongNgoaiKhoa> danhSachHoatDong;

    private final String FILE_DIEM_RL = "diemrenluyen_data";
    private final String FILE_HOAT_DONG = "hoatdong_data";
    
    // Các lớp phụ thuộc
    private XuLyDuLieu xuLyDuLieu;
    private DichVuTinhDiem dichVuTinhDiem;
    private QuanLySinhVien quanLySinhVien; 

    // Constructor: Nhận các phụ thuộc và tải dữ liệu
    public QuanLyRenLuyen(XuLyDuLieu xuLyDuLieu, DichVuTinhDiem dichVuTinhDiem, QuanLySinhVien quanLySinhVien) {
        this.xuLyDuLieu = xuLyDuLieu;
        this.dichVuTinhDiem = dichVuTinhDiem;
        this.quanLySinhVien = quanLySinhVien;
        
        // Tải dữ liệu điểm rèn luyện
        this.danhSachDiemRL = (List<DiemRenLuyen>) xuLyDuLieu.docDuLieu(FILE_DIEM_RL, DiemRenLuyen.class);
        if (this.danhSachDiemRL == null) this.danhSachDiemRL = new ArrayList<>();

        // Tải dữ liệu hoạt động
        this.danhSachHoatDong = (List<HoatDongNgoaiKhoa>) xuLyDuLieu.docDuLieu(FILE_HOAT_DONG, HoatDongNgoaiKhoa.class);
        if (this.danhSachHoatDong == null) this.danhSachHoatDong = new ArrayList<>();
    }
    
    private void luuDuLieu() {
        xuLyDuLieu.luuDuLieu(danhSachDiemRL, FILE_DIEM_RL);
        xuLyDuLieu.luuDuLieu(danhSachHoatDong, FILE_HOAT_DONG);
    }

    // ---------------------- LOGIC RÈN LUYỆN -----------------------
    
   
     // Ghi nhận một hoạt động ngoại khóa mới.
    
    public void themHoatDong(HoatDongNgoaiKhoa hoatDong) {
        if (quanLySinhVien.timKiemTheoMa(hoatDong.getMaSinhVien()) != null) {
            
            // Tính toán điểm cộng ngay khi thêm hoạt động (sử dụng DichVuTinhDiem)
            int diemCong = dichVuTinhDiem.tinhDiemCongHoatDong(hoatDong);
            hoatDong.setDiemCong(diemCong); 
            
            danhSachHoatDong.add(hoatDong);
            luuDuLieu();
        } else {
            System.err.println("Không tìm thấy sinh viên để thêm hoạt động.");
        }
    }
    
    
     // Tính tổng điểm cộng từ hoạt động ngoại khóa trong một kỳ.
     
    public int tinhTongDiemCongHoatDong(String maSV, String maHK) {
        int tongDiem = 0;
        for (HoatDongNgoaiKhoa hd : danhSachHoatDong) {
            if (hd.getMaHocKy().equals(maHK) && hd.getMaSinhVien().equalsIgnoreCase(maSV)) {
                tongDiem += hd.getDiemCong();
            }
        }
        return tongDiem;
    }
    
}
     // Tính tổng điểm rèn luyện cuối cùng cho một sinh viên trong một kỳ.

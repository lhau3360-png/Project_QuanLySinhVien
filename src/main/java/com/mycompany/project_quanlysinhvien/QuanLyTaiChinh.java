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

public class QuanLyTaiChinh {
    
    private List<GiaoDichHocPhi> danhSachGiaoDich;
    private final String TEN_FILE = "giaodichhocphi_data";
    
    // Các lớp phụ thuộc
    private XuLyDuLieu xuLyDuLieu;
    private QuanLySinhVien quanLySinhVien; 

    // Constructor
    public QuanLyTaiChinh(XuLyDuLieu xuLyDuLieu, QuanLySinhVien quanLySinhVien) {
        this.xuLyDuLieu = xuLyDuLieu;
        this.quanLySinhVien = quanLySinhVien;
        
        // Tải dữ liệu
        this.danhSachGiaoDich = (List<GiaoDichHocPhi>) xuLyDuLieu.docDuLieu(TEN_FILE, GiaoDichHocPhi.class);
        if (this.danhSachGiaoDich == null) {
            this.danhSachGiaoDich = new ArrayList<>();
        }
    }
    
    private void luuDuLieu() {
        xuLyDuLieu.luuDuLieu(danhSachGiaoDich, TEN_FILE);
    }

    // ---------------------- C R U D & LOGIC -----------------------
    
    /**
     * Ghi nhận một giao dịch học phí mới (Nộp tiền hoặc Công nợ).
     * @param giaoDich GiaoDichHocPhi mới
     */
    public void ghiNhanGiaoDich(GiaoDichHocPhi giaoDich) {
        // Kiểm tra tính hợp lệ của Mã SV trước khi thêm
        if (quanLySinhVien.timKiemTheoMa(giaoDich.getMaSinhVien()) != null) {
            danhSachGiaoDich.add(giaoDich);
            luuDuLieu();
        } else {
            System.err.println("Khong tim thay sinh vien de ghi nhan giao dich.");
        }
    }
    
    /**
     * Tính toán công nợ học phí của một sinh viên trong một kỳ học.
     * @param maSV Mã sinh viên
     * @param maHK Mã học kỳ
     * @return Số tiền còn nợ (Dương) hoặc dư (Âm).
     */
    public double tinhCongNoHocPhi(String maSV, String maHK) {
        double tongCongNo = 0;
        
        for (GiaoDichHocPhi gd : danhSachGiaoDich) {
            if (gd.getMaSinhVien().equalsIgnoreCase(maSV) && gd.getMaHocKy().equalsIgnoreCase(maHK)) {
                
                // Quy ước:
                // - Giao dịch 'Nộp' làm giảm công nợ (Sử dụng số tiền âm)
                // - Giao dịch 'Công nợ' làm tăng công nợ (Sử dụng số tiền dương)
                
                if (gd.getLoaiGiaoDich().equalsIgnoreCase("Nộp")) {
                    tongCongNo -= gd.getSoTien();
                } else if (gd.getLoaiGiaoDich().equalsIgnoreCase("Công nợ")) {
                    tongCongNo += gd.getSoTien();
                }
            }
        }
        return tongCongNo;
    }
    
    /**
     * Liệt kê sinh viên đang có công nợ (Báo cáo cơ bản).
     */
    public List<SinhVien> lietKeSinhVienCongNo(String maHK) {
        List<SinhVien> svCongNo = new ArrayList<>();
        // Logic phức tạp, cần duyệt qua tất cả SV và tính toán công nợ của họ
        for (SinhVien sv : quanLySinhVien.getDanhSachSinhVien()) {
            double no = tinhCongNoHocPhi(sv.getMaSinhVien(), maHK);
            if (no > 0) {
                svCongNo.add(sv);
            }
        }
        return svCongNo;
    }
    
    // ... (Các phương thức khác: suaGiaoDich, xoaGiaoDich) ...
}
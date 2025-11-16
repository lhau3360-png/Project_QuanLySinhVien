package com.mycompany.project_quanlysinhvien;

import java.util.List;

public class DichVuTinhDiem {

    // -------------------------------------------------------------------
    //         1. LOGIC TÍNH GPA HỌC TẬP
    // -------------------------------------------------------------------

    public double tinhGPA(List<KetQuaHocTap> danhSachKetQua, QuanLyHocPhan quanLyHocPhan) {
        if (danhSachKetQua == null || danhSachKetQua.isEmpty()) {
            return 0.0;
        }

        double tongDiemNhanTinChi = 0;
        int tongTinChiTichLuy = 0;

        for (KetQuaHocTap ketQua : danhSachKetQua) {
            // Lấy số tín chỉ từ lớp QuanLyHocPhan
            HocPhan hp = quanLyHocPhan.timKiemTheoMa(ketQua.getMaHocPhan());
            
            // Chỉ tính điểm và tín chỉ của học phần Đạt
            if (hp != null && ketQua.getKetQua().equalsIgnoreCase("Đạt")) {
                int tinChi = hp.getSoTinChi();
                tongDiemNhanTinChi += ketQua.getDiemHe4() * tinChi;
                tongTinChiTichLuy += tinChi;
            }
        }
        return tongTinChiTichLuy > 0 ? tongDiemNhanTinChi / tongTinChiTichLuy : 0.0;
    }

    public double tinhDiemTongKet(double diemThanhPhan, double diemCuoiKy) {
        double tongKet = (diemThanhPhan * 0.4) + (diemCuoiKy * 0.6);
        
        // Cập nhật thuộc tính diemHe10 (Làm tròn 2 chữ số thập phân)
        tongKet = Math.round(tongKet * 100.0) / 100.0; 
        
        return tongKet;
    }
    
    public double quyDoiThang4(double diemHe10) {
        if (diemHe10 >= 8.5) return 4.0;
        if (diemHe10 >= 7.0) return 3.0;
        if (diemHe10 >= 5.5) return 2.0;
        if (diemHe10 >= 4.0) return 1.0;
        return 0.0;
    }
    
    // PHƯƠNG THỨC MỚI: Xác định kết quả Đạt/Không đạt
    public String xacDinhKetQua(double diemHe10, double diemHe4) {
        // Điều kiện: hệ 4 > 1.0 HOẶC hệ 10 > 4.0
        return (diemHe4 > 1.0 || diemHe10 > 4.0) ? "Đạt" : "Không đạt";
    }
    
    public String xepLoaiHocLuc(double gpa) {
        if (gpa >= 3.6) return "Xuat sac";
        if (gpa >= 3.2) return "Gioi";
        if (gpa >= 2.5) return "Kha";
        if (gpa >= 2.0) return "Trung binh";
        return "Yeu";
    }
    
    // LOGIC TÍNH ĐIỂM RÈN LUYỆN (Training Score)
    public int tinhDiemCongHoatDong(HoatDongNgoaiKhoa hoatDong) {
        int diemCong = 0;
        String viTri = hoatDong.getViTri().toLowerCase();

        if (viTri.contains("ban chu nhiem") || viTri.contains("truong ban")) {
            diemCong = 20;
        } else if (viTri.contains("truong nhom") || viTri.contains("pho ban")) {
            diemCong = 15;
        } else if (viTri.contains("thanh vien chap hanh")) {
            diemCong = 10;
        } else {
            diemCong = 5; // Thành viên thường
        }
        return diemCong;
    }
    
    public String xepLoaiRenLuyen(int diemRL) {
        if (diemRL >= 90) return "Xuat sac";
        if (diemRL >= 80) return "Tot";
        if (diemRL >= 70) return "Kha";
        if (diemRL >= 60) return "Trung binh";
        return "Yeu";
    }
}
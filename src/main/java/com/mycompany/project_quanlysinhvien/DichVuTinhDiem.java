/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.project_quanlysinhvien;

/**
 *
 * @author LENOVO
 */
import java.util.List;

/**
 * Lớp chứa các dịch vụ logic nghiệp vụ liên quan đến tính toán điểm số,
 * đảm bảo nguyên tắc Đơn trách nhiệm (SRP).
 */
public class DichVuTinhDiem {

    // -------------------------------------------------------------------
    //         1. LOGIC TÍNH GPA HỌC TẬP
    // -------------------------------------------------------------------

    /**
     * Tính Điểm Trung bình Tích lũy (Cumulative GPA) từ danh sách kết quả học tập.
     * Cần tham chiếu đến QuanLyHocPhan để lấy số tín chỉ.
     * * @param danhSachKetQua Danh sách các đối tượng KetQuaHocTap
     * @param quanLyHocPhan Đối tượng quản lý Học phần (Dependency Injection)
     * @return Điểm GPA tích lũy
     */
    public double tinhGPATichLuy(List<KetQuaHocTap> danhSachKetQua, QuanLyHocPhan quanLyHocPhan) {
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


    public double quyDoiThang4(double diemHe10) {
        if (diemHe10 >= 9.0) return 4.0;
        if (diemHe10 >= 8.0) return 3.5;
        if (diemHe10 >= 7.0) return 3.0;
        if (diemHe10 >= 6.0) return 2.5;
        if (diemHe10 >= 5.0) return 2.0;
        return 0.0;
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
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.project_quanlysinhvien;

/**
 *
 * @author LENOVO
 */
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Excute {
    
    public static void main(String[] args) {
        
        System.out.println("--- kHOI DONG HE THONG QUAN LY SINH VIEN ---");
        
        // 1. KHỞI TẠO DỊCH VỤ CƠ SỞ (Base Services - Không phụ thuộc ai)
        XuLyDuLieu xuLyDuLieu = new XuLyDuLieu();
        DichVuTinhDiem dichVuTinhDiem = new DichVuTinhDiem(); // Logic tính toán
        
        // 2. KHỞI TẠO CÁC LỚP QUẢN LÝ ĐỘC LẬP (Primary Managers - Chỉ cần XuLyDuLieu)
        QuanLyHocPhan quanLyHocPhan = new QuanLyHocPhan(xuLyDuLieu);
        QuanLySinhVien quanLySinhVien = new QuanLySinhVien(xuLyDuLieu);
        // QuanLyHocKy quanLyHocKy = new QuanLyHocKy(xuLyDuLieu); // (Giả định đã code)
        
        // 3. KHỞI TẠO CÁC LỚP QUẢN LÝ PHỤ THUỘC (Injecting Dependencies)
        // Các Manager này cần các Manager khác để hoạt động
        QuanLyHocBong quanLyHocBong = new QuanLyHocBong(xuLyDuLieu, quanLySinhVien);
        QuanLyTaiChinh quanLyTaiChinh = new QuanLyTaiChinh(xuLyDuLieu, quanLySinhVien);
        
        // QuanLyHocVu và QuanLyRenLuyen là các lớp phức tạp nhất
        QuanLyHocVu quanLyHocVu = new QuanLyHocVu(xuLyDuLieu, dichVuTinhDiem, quanLyHocPhan, quanLySinhVien);
        QuanLyRenLuyen quanLyRenLuyen = new QuanLyRenLuyen(xuLyDuLieu, dichVuTinhDiem, quanLySinhVien); // Không cần QLHP ở đây

}
}

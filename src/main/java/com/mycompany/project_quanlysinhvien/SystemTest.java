package com.mycompany.project_quanlysinhvien;

public class SystemTest {
    public static void main(String[] args) {
        System.out.println("=== KIỂM TRA HỆ THỐNG QUẢN LÝ SINH VIÊN ===");
        
        try {
            XuLyDuLieu xuLyDuLieu = new XuLyDuLieu();
            DichVuTinhDiem dichVuTinhDiem = new DichVuTinhDiem();
            QuanLySinhVien qlsv = new QuanLySinhVien(xuLyDuLieu);
            QuanLyHocPhan qlhp = new QuanLyHocPhan(xuLyDuLieu);
            
            System.out.println("✅ Khởi tạo thành công!");
            
            System.out.println("\n=== DANH SÁCH SINH VIÊN ===");
            for (SinhVien sv : qlsv.layDanhSach()) {
                System.out.printf("Mã: %s | Tên: %s | GPA: %.2f%n", 
                    sv.getMaSinhVien(), sv.getHoTen(), sv.getDiemTBTL());
            }
            
            System.out.println("\n=== DANH SÁCH HỌC PHẦN ===");
            for (HocPhan hp : qlhp.layDanhSach()) {
                System.out.printf("Mã: %s | Tên: %s | TC: %d%n",
                    hp.getMaHocPhan(), hp.getTenHocPhan(), hp.getSoTinChi());
            }
            
            System.out.println("\n=== TEST TÌM KIẾM ===");
            SinhVien sv = qlsv.timKiemTheoMa("SV001");
            if (sv != null) {
                System.out.println("Tìm thấy: " + sv.getHoTen());
            } else {
                System.out.println("Không tìm thấy SV001");
            }
            
            System.out.println("\n✅ TẤT CẢ KIỂM TRA HOÀN TẤT!");
            
        } catch (Exception e) {
            System.err.println("❌ Lỗi trong quá trình kiểm tra: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
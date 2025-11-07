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
        
        System.out.println("-> [SUCCESS] Đã tải thành công " + QuanLySinhVien.layTongSoSinhVien() + " hồ sơ sinh viên.");
        
        // 4. CHẠY THỬ NGHIỆM (DEMO)
        demo(quanLySinhVien, quanLyHocPhan, quanLyHocVu, quanLyTaiChinh, quanLyRenLuyen);
    }
    
    public static void demo(
        QuanLySinhVien qlsv, QuanLyHocPhan qlhp, QuanLyHocVu qlhv, 
        QuanLyTaiChinh qltc, QuanLyRenLuyen qlrl) {
        
        System.out.println("\n================ DEMO CHỨC NĂNG ==================");

        // --- DEMO 1: Thêm Sinh viên và Học phần mới ---
        System.out.println("\n--- 1. Thêm mới dữ liệu ---");
        SinhVien sv1 = new SinhVien("001", "Nguyễn Văn A", LocalDate.of(2002, 1, 15), "Hà Nội", "0901", "a@mail.com",
                                     "SV001", "CNTT", 2020, 0.0, 0, "Đang học");
        qlsv.them(sv1); 

        HocPhan hp1 = new HocPhan("HP001", "Lập trình OOP", 3, "CNTT", true);
        qlhp.them(hp1);
        System.out.println("Thêm SV001 và HP001 thành công.");

        // --- DEMO 2: LOGIC HỌC VỤ & CẬP NHẬT CHÉO ---
        System.out.println("\n--- 2. Nhập điểm và Cập nhật GPA ---");
        KetQuaHocTap kq1 = new KetQuaHocTap("SV001", "HP001", "HK12024", 8.0, 7.5, 7.7, 0, "Đạt");
        
        if(qlhv.nhapDiem(kq1)) {
             // Sau khi nhập điểm, GPA của SV001 đã được tính lại và lưu vào hồ sơ
             System.out.println("Nhập điểm và cập nhật GPA SV001 thành công.");
             System.out.println("GPA Mới: " + qlsv.timKiemTheoMa("SV001").getDiemTBTL());
        }

        // --- DEMO 3: LOGIC TÀI CHÍNH ---
        System.out.println("\n--- 3. Ghi nhận giao dịch và Công nợ ---");
        // Giả sử công nợ 5,000,000 VNĐ
        GiaoDichHocPhi gd1 = new GiaoDichHocPhi("GD001", "SV001", "HK12024", 5000000, "Công nợ", LocalDateTime.now());
        qltc.ghiNhanGiaoDich(gd1);

        // Giả sử nộp 3,000,000 VNĐ
        GiaoDichHocPhi gd2 = new GiaoDichHocPhi("GD002", "SV001", "HK12024", -3000000, "Nộp", LocalDateTime.now());
        qltc.ghiNhanGiaoDich(gd2);
        
        System.out.println("Công nợ còn lại của SV001: " + qltc.tinhCongNoHocPhi("SV001", "HK12024") + " VNĐ"); // Kết quả phải là 2,000,000

        // --- DEMO 4: KẾ THỪA VÀ ĐA HÌNH ---
        System.out.println("\n--- 4. Kiểm tra Kế thừa/Đa hình ---");
        SinhVien svTim = qlsv.timKiemTheoMa("SV001");
        if(svTim != null) {
            svTim.hienThiThongTinChuyenBiet(); // Gọi phương thức ghi đè từ ConNguoi
        }
    }
}

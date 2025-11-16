package com.mycompany.project_quanlysinhvien;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class Excute {
    
    private static XuLyDuLieu xuLyDuLieu;
    private static DichVuTinhDiem dichVuTinhDiem;
    private static QuanLyHocPhan quanLyHocPhan;
    private static QuanLySinhVien quanLySinhVien;
    private static QuanLyHocKy quanLyHocKy;
    private static QuanLyHocVu quanLyHocVu;
    private static QuanLyRenLuyen quanLyRenLuyen;
    private static BaoCaoSinhVien baoCaoSinhVien;
    
    public static void main(String[] args) {
        System.out.println("=== KHOI DONG HE THONG QUAN LY SINH VIEN ===");
        
        khoiTaoHeThong();
        chayMenuChinh();
    }
    
    private static void khoiTaoHeThong() {
        xuLyDuLieu = new XuLyDuLieu();
        dichVuTinhDiem = new DichVuTinhDiem();
        quanLyHocPhan = new QuanLyHocPhan(xuLyDuLieu);
        quanLySinhVien = new QuanLySinhVien(xuLyDuLieu);
        quanLyHocKy = new QuanLyHocKy(xuLyDuLieu);
        
        quanLyHocVu = new QuanLyHocVu(xuLyDuLieu, dichVuTinhDiem, quanLyHocPhan, quanLySinhVien, quanLyHocKy);
        quanLyRenLuyen = new QuanLyRenLuyen(xuLyDuLieu, dichVuTinhDiem, quanLySinhVien, quanLyHocKy);
        baoCaoSinhVien = new BaoCaoSinhVien(quanLySinhVien, quanLyHocVu, dichVuTinhDiem, xuLyDuLieu);
        
        System.out.println(">>> He thong da khoi tao thanh cong!");
        System.out.println(">>> Tong so sinh vien: " + quanLySinhVien.layDanhSach().size());
        System.out.println(">>> Tong so hoc phan: " + quanLyHocPhan.layDanhSach().size());
        System.out.println(">>> Tong so hoc ky: " + quanLyHocKy.layDanhSach().size());
        System.out.println(">>> Tong so ket qua hoc tap: " + quanLyHocVu.layDanhSach().size());
        System.out.println(">>> Tong so diem ren luyen: " + quanLyRenLuyen.layDanhSachDiemRL().size());
    }
    
    private static void chayMenuChinh() {
        while (true) {
            System.out.println("\n=== HE THONG QUAN LY SINH VIEN ===");
            System.out.println("1. Quan ly Sinh vien");
            System.out.println("2. Quan ly Hoc phan");
            System.out.println("3. Quan ly Hoc ky");
            System.out.println("4. Quan ly Ket qua hoc tap");
            System.out.println("5. Quan ly Ren luyen");
            System.out.println("6. Thong ke va Bao cao");
            System.out.println("0. Thoat");
            
            int choice = Input.nhapSoNguyen("lua chon", 0, 6);
            
            switch (choice) {
                case 1:
                    menuQuanLySinhVien();
                    break;
                case 2:
                    menuQuanLyHocPhan();
                    break;
                case 3:
                    menuQuanLyHocKy();
                    break;
                case 4:
                    menuQuanLyHocVu();
                    break;
                case 5:
                    menuQuanLyRenLuyen();
                    break;
                case 6:
                    menuThongKeBaoCao();
                    break;
                case 0:
                    System.out.println(">>> Cam on da su dung he thong!");
                    return;
            }
        }
    }
    
    // ==================== QUAN LY SINH VIEN ====================
    private static void menuQuanLySinhVien() {
        while (true) {
            System.out.println("\n=== QUAN LY SINH VIEN ===");
            System.out.println("1. Them sinh vien");
            System.out.println("2. Sua thong tin sinh vien");
            System.out.println("3. Xoa sinh vien");
            System.out.println("4. Tim sinh vien theo ma");
            System.out.println("5. Tim sinh vien theo ten");
            System.out.println("6. Hien thi tat ca sinh vien");
            System.out.println("7. Danh sach sinh vien canh bao");
            System.out.println("0. Quay lai");
            
            int choice = Input.nhapSoNguyen("lua chon", 0, 7);
            
            switch (choice) {
                case 1:
                    themSinhVien();
                    break;
                case 2:
                    suaSinhVien();
                    break;
                case 3:
                    xoaSinhVien();
                    break;
                case 4:
                    timSinhVienTheoMa();
                    break;
                case 5:
                    timSinhVienTheoTen();
                    break;
                case 6:
                    hienThiTatCaSinhVien();
                    break;
                case 7:
                    hienThiSinhVienCanhBao();
                    break;
                case 0:
                    return;
            }
        }
    }
    
    private static void themSinhVien() {
        System.out.println("\n--- THEM SINH VIEN MOI ---");
        
        String maSV = Input.nhapMaSinhVien();
        String cccd = Input.nhapCCCD();
        String hoTen = Input.nhapHoTen();
        LocalDate ngaySinh = Input.nhapNgaySinh();
        String diaChi = Input.nhapDiaChi();
        String soDienThoai = Input.nhapSoDienThoai();
        String email = Input.nhapEmail();
        String khoaHoc = Input.nhapKhoaHoc();
        int namNhapHoc = Input.nhapNamHoc();
        double diemTBTL = Input.nhapDiem("diem TBTL", 0, 4);
        int tongTinChi = Input.nhapSoNguyen("tong tin chi", 0, 200);
        String tinhTrang = Input.nhapTinhTrang();
        
        SinhVien sv = new SinhVien(cccd, hoTen, ngaySinh, diaChi, soDienThoai, email,
                                  maSV, khoaHoc, namNhapHoc, diemTBTL, tongTinChi, tinhTrang);
        
        if (quanLySinhVien.them(sv)) {
            System.out.println(">>> THEM SINH VIEN THANH CONG!");
        } else {
            System.out.println(">>> LOI: THEM SINH VIEN THAT BAI!");
        }
    }
    
    private static void suaSinhVien() {
        System.out.println("\n--- SUA THONG TIN SINH VIEN ---");
        String maSV = Input.nhapMaSinhVien();
        
        SinhVien svCu = quanLySinhVien.timKiemTheoMa(maSV);
        if (svCu == null) {
            System.out.println(">>> KHONG TIM THAY SINH VIEN!");
            return;
        }
        
        System.out.println("Thong tin hien tai:");
        svCu.hienThiThongTinChuyenBiet();
        
        System.out.println("\nNhap thong tin moi:");
        String cccd = Input.nhapCCCD();
        String hoTen = Input.nhapHoTen();
        LocalDate ngaySinh = Input.nhapNgaySinh();
        String diaChi = Input.nhapDiaChi();
        String soDienThoai = Input.nhapSoDienThoai();
        String email = Input.nhapEmail();
        String khoaHoc = Input.nhapKhoaHoc();
        int namNhapHoc = Input.nhapNamHoc();
        double diemTBTL = Input.nhapDiem("diem TBTL", 0, 4);
        int tongTinChi = Input.nhapSoNguyen("tong tin chi", 0, 200);
        String tinhTrang = Input.nhapTinhTrang();
        
        SinhVien svMoi = new SinhVien(cccd, hoTen, ngaySinh, diaChi, soDienThoai, email,
                                     maSV, khoaHoc, namNhapHoc, diemTBTL, tongTinChi, tinhTrang);
        
        if (quanLySinhVien.sua(maSV, svMoi)) {
            System.out.println(">>> SUA THONG TIN THANH CONG!");
        } else {
            System.out.println(">>> LOI: SUA THONG TIN THAT BAI!");
        }
    }
    
    private static void xoaSinhVien() {
        System.out.println("\n--- XOA SINH VIEN ---");
        String maSV = Input.nhapMaSinhVien();
        
        if (quanLySinhVien.xoa(maSV)) {
            System.out.println(">>> XOA SINH VIEN THANH CONG!");
        } else {
            System.out.println(">>> LOI: XOA SINH VIEN THAT BAI!");
        }
    }
    
    private static void timSinhVienTheoMa() {
        System.out.println("\n--- TIM SINH VIEN THEO MA ---");
        String maSV = Input.nhapMaSinhVien();
        
        SinhVien sv = quanLySinhVien.timKiemTheoMa(maSV);
        if (sv != null) {
            sv.hienThiThongTinChuyenBiet();
        } else {
            System.out.println(">>> KHONG TIM THAY SINH VIEN!");
        }
    }
    
    private static void timSinhVienTheoTen() {
        System.out.println("\n--- TIM SINH VIEN THEO TEN ---");
        String ten = Input.nhapChuoi("Nhap ten can tim: ");
        
        List<SinhVien> dsTimThay = quanLySinhVien.timKiemTheoTen(ten);
        if (!dsTimThay.isEmpty()) {
            System.out.println(">>> Tim thay " + dsTimThay.size() + " sinh vien:");
            for (SinhVien sv : dsTimThay) {
                sv.hienThiThongTinChuyenBiet();
                System.out.println("-------------------");
            }
        } else {
            System.out.println(">>> KHONG TIM THAY SINH VIEN NAO!");
        }
    }
    
    private static void hienThiTatCaSinhVien() {
        System.out.println("\n--- DANH SACH TAT CA SINH VIEN ---");
        List<SinhVien> dsSinhVien = quanLySinhVien.layDanhSach();
        
        if (dsSinhVien.isEmpty()) {
            System.out.println(">>> DANH SACH TRONG!");
            return;
        }
        
        System.out.println(">>> Tong so: " + dsSinhVien.size() + " sinh vien");
        for (SinhVien sv : dsSinhVien) {
            sv.hienThiThongTinChuyenBiet();
            System.out.println("-------------------");
        }
    }
    
    private static void hienThiSinhVienCanhBao() {
        System.out.println("\n--- SINH VIEN CANH BAO HOC TAP ---");
        List<SinhVien> dsCanhBao = quanLySinhVien.lietKeSinhVienCanhBao();
        
        if (dsCanhBao.isEmpty()) {
            System.out.println(">>> KHONG CO SINH VIEN NAO BI CANH BAO!");
            return;
        }
        
        System.out.println(">>> Co " + dsCanhBao.size() + " sinh vien bi canh bao:");
        for (SinhVien sv : dsCanhBao) {
            System.out.println("Ma SV: " + sv.getMaSinhVien() + " | Ten: " + sv.getHoTen());
            System.out.println("GPA: " + String.format("%.2f", sv.getDiemTBTL()) + " | Khoa: " + sv.getKhoaHoc());
            System.out.println("-------------------");
        }
    }
    
    // ==================== QUAN LY HOC PHAN ====================
    private static void menuQuanLyHocPhan() {
        while (true) {
            System.out.println("\n=== QUAN LY HOC PHAN ===");
            System.out.println("1. Them hoc phan");
            System.out.println("2. Sua hoc phan");
            System.out.println("3. Xoa hoc phan");
            System.out.println("4. Tim hoc phan theo ma");
            System.out.println("5. Hien thi tat ca hoc phan");
            System.out.println("6. Danh sach hoc phan bat buoc");
            System.out.println("0. Quay lai");
            
            int choice = Input.nhapSoNguyen("lua chon", 0, 6);
            
            switch (choice) {
                case 1:
                    themHocPhan();
                    break;
                case 2:
                    suaHocPhan();
                    break;
                case 3:
                    xoaHocPhan();
                    break;
                case 4:
                    timHocPhanTheoMa();
                    break;
                case 5:
                    hienThiTatCaHocPhan();
                    break;
                case 6:
                    hienThiHocPhanBatBuoc();
                    break;
                case 0:
                    return;
            }
        }
    }
    
    private static void themHocPhan() {
        System.out.println("\n--- THEM HOC PHAN MOI ---");
        
        String maHP = Input.nhapMaHocPhan();
        String tenHP = Input.nhapTenHocPhan();
        int soTinChi = Input.nhapSoTinChi();
        String khoaQuanLy = Input.nhapKhoaQuanLy();
        boolean laMonBatBuoc = Input.nhapBoolean("La mon bat buoc");
        
        HocPhan hp = new HocPhan(maHP, tenHP, soTinChi, khoaQuanLy, laMonBatBuoc);
        
        if (quanLyHocPhan.them(hp)) {
            System.out.println(">>> THEM HOC PHAN THANH CONG!");
        } else {
            System.out.println(">>> LOI: THEM HOC PHAN THAT BAI!");
        }
    }
    
    private static void suaHocPhan() {
        System.out.println("\n--- SUA HOC PHAN ---");
        String maHP = Input.nhapMaHocPhan();
        
        HocPhan hpCu = quanLyHocPhan.timKiemTheoMa(maHP);
        if (hpCu == null) {
            System.out.println(">>> KHONG TIM THAY HOC PHAN!");
            return;
        }
        
        System.out.println("Thong tin hien tai:");
        hpCu.hienThiChiTiet();
        
        System.out.println("\nNhap thong tin moi:");
        String tenHP = Input.nhapTenHocPhan();
        int soTinChi = Input.nhapSoTinChi();
        String khoaQuanLy = Input.nhapKhoaQuanLy();
        boolean laMonBatBuoc = Input.nhapBoolean("La mon bat buoc");
        
        HocPhan hpMoi = new HocPhan(maHP, tenHP, soTinChi, khoaQuanLy, laMonBatBuoc);
        
        if (quanLyHocPhan.sua(maHP, hpMoi)) {
            System.out.println(">>> SUA HOC PHAN THANH CONG!");
        } else {
            System.out.println(">>> LOI: SUA HOC PHAN THAT BAI!");
        }
    }
    
    private static void xoaHocPhan() {
        System.out.println("\n--- XOA HOC PHAN ---");
        String maHP = Input.nhapMaHocPhan();
        
        if (quanLyHocPhan.xoa(maHP)) {
            System.out.println(">>> XOA HOC PHAN THANH CONG!");
        } else {
            System.out.println(">>> LOI: XOA HOC PHAN THAT BAI!");
        }
    }
    
    private static void timHocPhanTheoMa() {
        System.out.println("\n--- TIM HOC PHAN THEO MA ---");
        String maHP = Input.nhapMaHocPhan();
        
        HocPhan hp = quanLyHocPhan.timKiemTheoMa(maHP);
        if (hp != null) {
            hp.hienThiChiTiet();
        } else {
            System.out.println(">>> KHONG TIM THAY HOC PHAN!");
        }
    }
    
    private static void hienThiTatCaHocPhan() {
        System.out.println("\n--- DANH SACH TAT CA HOC PHAN ---");
        List<HocPhan> dsHocPhan = quanLyHocPhan.layDanhSach();
        
        if (dsHocPhan.isEmpty()) {
            System.out.println(">>> DANH SACH TRONG!");
            return;
        }
        
        System.out.println(">>> Tong so: " + dsHocPhan.size() + " hoc phan");
        for (HocPhan hp : dsHocPhan) {
            hp.hienThiChiTiet();
        }
    }
    
    private static void hienThiHocPhanBatBuoc() {
        System.out.println("\n--- HOC PHAN BAT BUOC ---");
        List<HocPhan> dsBatBuoc = quanLyHocPhan.lietKeHocPhanBatBuoc();
        
        if (dsBatBuoc.isEmpty()) {
            System.out.println(">>> KHONG CO HOC PHAN BAT BUOC!");
            return;
        }
        
        System.out.println(">>> Co " + dsBatBuoc.size() + " hoc phan bat buoc:");
        for (HocPhan hp : dsBatBuoc) {
            hp.hienThiChiTiet();
        }
    }
    
    // ==================== QUAN LY HOC KY ====================
    private static void menuQuanLyHocKy() {
        while (true) {
            System.out.println("\n=== QUAN LY HOC KY ===");
            System.out.println("1. Them hoc ky");
            System.out.println("2. Sua hoc ky");
            System.out.println("3. Xoa hoc ky");
            System.out.println("4. Tim hoc ky theo ma");
            System.out.println("5. Hien thi tat ca hoc ky");
            System.out.println("6. Hoc ky hien tai");
            System.out.println("7. Danh sach hoc ky da ket thuc");
            System.out.println("0. Quay lai");
            
            int choice = Input.nhapSoNguyen("lua chon", 0, 7);
            
            switch (choice) {
                case 1:
                    themHocKy();
                    break;
                case 2:
                    suaHocKy();
                    break;
                case 3:
                    xoaHocKy();
                    break;
                case 4:
                    timHocKyTheoMa();
                    break;
                case 5:
                    hienThiTatCaHocKy();
                    break;
                case 6:
                    hienThiHocKyHienTai();
                    break;
                case 7:
                    hienThiHocKyDaKetThuc();
                    break;
                case 0:
                    return;
            }
        }
    }
    
    private static void themHocKy() {
        System.out.println("\n--- THEM HOC KY MOI ---");
        
        String maHK = Input.nhapMaHocKy();
        int namHoc = Input.nhapSoNguyen("nam hoc", 2000, 2030);
        int sttHocKy = Input.nhapSoNguyen("so thu tu hoc ky (1 hoac 2)", 1, 2);
        
        System.out.println("Nhap ngay bat dau:");
        LocalDate ngayBatDau = Input.nhapNgayBatDau();
        
        System.out.println("Nhap ngay ket thuc (phai sau ngay bat dau " + ngayBatDau + "):");
        LocalDate ngayKetThuc = Input.nhapNgayKetThucSauNgayBatDau(ngayBatDau);
        
        HocKy hk = new HocKy(maHK, namHoc, sttHocKy, ngayBatDau, ngayKetThuc);
        
        if (quanLyHocKy.them(hk)) {
            System.out.println(">>> THEM HOC KY THANH CONG!");
        } else {
            System.out.println(">>> LOI: THEM HOC KY THAT BAI!");
        }
    }
    
    private static void suaHocKy() {
        System.out.println("\n--- SUA HOC KY ---");
        String maHK = Input.nhapMaHocKy();
        
        HocKy hkCu = quanLyHocKy.timKiemTheoMa(maHK);
        if (hkCu == null) {
            System.out.println(">>> KHONG TIM THAY HOC KY!");
            return;
        }
        
        System.out.println("Thong tin hien tai:");
        System.out.println("Ma HK: " + hkCu.getMaHocKy() + " | Nam hoc: " + hkCu.getNamHoc());
        System.out.println("Ngay bat dau: " + hkCu.getNgayBatDau() + " | Ngay ket thuc: " + hkCu.getNgayKetThuc());
        
        System.out.println("\nNhap thong tin moi:");
        int namHoc = Input.nhapSoNguyen("nam hoc", 2000, 2030);
        int sttHocKy = Input.nhapSoNguyen("so thu tu hoc ky (1 hoac 2)", 1, 2);
        
        System.out.println("Nhap ngay bat dau:");
        LocalDate ngayBatDau = Input.nhapNgayBatDau();
        
        System.out.println("Nhap ngay ket thuc (phai sau ngay bat dau " + ngayBatDau + "):");
        LocalDate ngayKetThuc = Input.nhapNgayKetThucSauNgayBatDau(ngayBatDau);
        
        HocKy hkMoi = new HocKy(maHK, namHoc, sttHocKy, ngayBatDau, ngayKetThuc);
        
        if (quanLyHocKy.sua(maHK, hkMoi)) {
            System.out.println(">>> SUA HOC KY THANH CONG!");
        } else {
            System.out.println(">>> LOI: SUA HOC KY THAT BAI!");
        }
    }
    
    private static void xoaHocKy() {
        System.out.println("\n--- XOA HOC KY ---");
        String maHK = Input.nhapMaHocKy();
        
        if (quanLyHocKy.xoa(maHK)) {
            System.out.println(">>> XOA HOC KY THANH CONG!");
        } else {
            System.out.println(">>> LOI: XOA HOC KY THAT BAI!");
        }
    }
    
    private static void timHocKyTheoMa() {
        System.out.println("\n--- TIM HOC KY THEO MA ---");
        String maHK = Input.nhapMaHocKy();
        
        HocKy hk = quanLyHocKy.timKiemTheoMa(maHK);
        if (hk != null) {
            System.out.println("Ma HK: " + hk.getMaHocKy() + " | Nam hoc: " + hk.getNamHoc());
            System.out.println("Ngay bat dau: " + hk.getNgayBatDau() + " | Ngay ket thuc: " + hk.getNgayKetThuc());
            System.out.println("Trang thai: " + (hk.dangDienRa() ? "Dang dien ra" : hk.daKetThuc() ? "Da ket thuc" : "Chua bat dau"));
        } else {
            System.out.println(">>> KHONG TIM THAY HOC KY!");
        }
    }
    
    private static void hienThiTatCaHocKy() {
        System.out.println("\n--- DANH SACH TAT CA HOC KY ---");
        List<HocKy> dsHocKy = quanLyHocKy.layDanhSach();
        
        if (dsHocKy.isEmpty()) {
            System.out.println(">>> DANH SACH TRONG!");
            return;
        }
        
        System.out.println(">>> Tong so: " + dsHocKy.size() + " hoc ky");
        for (HocKy hk : dsHocKy) {
            System.out.println("Ma HK: " + hk.getMaHocKy() + " | Nam hoc: " + hk.getNamHoc());
            System.out.println("Ngay bat dau: " + hk.getNgayBatDau() + " | Ngay ket thuc: " + hk.getNgayKetThuc());
            System.out.println("Trang thai: " + (hk.dangDienRa() ? "Dang dien ra" : hk.daKetThuc() ? "Da ket thuc" : "Chua bat dau"));
            System.out.println("-------------------");
        }
    }
    
    private static void hienThiHocKyHienTai() {
        System.out.println("\n--- HOC KY HIEN TAI ---");
        HocKy hkHienTai = quanLyHocKy.layHocKyHienTai();
        
        if (hkHienTai != null) {
            System.out.println("Ma HK: " + hkHienTai.getMaHocKy() + " | Nam hoc: " + hkHienTai.getNamHoc());
            System.out.println("Ngay bat dau: " + hkHienTai.getNgayBatDau() + " | Ngay ket thuc: " + hkHienTai.getNgayKetThuc());
        } else {
            System.out.println(">>> KHONG CO HOC KY NAO DANG DIEN RA!");
        }
    }
    
    private static void hienThiHocKyDaKetThuc() {
        System.out.println("\n--- HOC KY DA KET THUC ---");
        List<HocKy> dsDaKetThuc = quanLyHocKy.layDanhSachHocKyDaKetThuc();
        
        if (dsDaKetThuc.isEmpty()) {
            System.out.println(">>> KHONG CO HOC KY NAO DA KET THUC!");
            return;
        }
        
        System.out.println(">>> Co " + dsDaKetThuc.size() + " hoc ky da ket thuc:");
        for (HocKy hk : dsDaKetThuc) {
            System.out.println("Ma HK: " + hk.getMaHocKy() + " | Nam hoc: " + hk.getNamHoc());
            System.out.println("Ngay bat dau: " + hk.getNgayBatDau() + " | Ngay ket thuc: " + hk.getNgayKetThuc());
            System.out.println("-------------------");
        }
    }
    
    // ==================== QUAN LY HOC VU ====================
    private static void menuQuanLyHocVu() {
        while (true) {
            System.out.println("\n=== QUAN LY KET QUA HOC TAP ===");
            System.out.println("1. Them ket qua hoc tap");
            System.out.println("2. Sua ket qua hoc tap");
            System.out.println("3. Xoa ket qua hoc tap");
            System.out.println("4. Xem bang diem hoc ky");
            System.out.println("5. Xem bang diem toan khoa");
            System.out.println("6. Xem ket qua hoc ky");
            System.out.println("0. Quay lai");
            
            int choice = Input.nhapSoNguyen("lua chon", 0, 6);
            
            switch (choice) {
                case 1:
                    themKetQuaHocTap();
                    break;
                case 2:
                    suaKetQuaHocTap();
                    break;
                case 3:
                    xoaKetQuaHocTap();
                    break;
                case 4:
                    xemBangDiemHocKy();
                    break;
                case 5:
                    xemBangDiemToanKhoa();
                    break;
                case 6:
                    xemKetQuaHocKy();
                    break;
                case 0:
                    return;
            }
        }
    }
    
    private static void themKetQuaHocTap() {
        System.out.println("\n--- THEM KET QUA HOC TAP ---");
        
        String maKQ = Input.nhapMaKetQua();
        String maSV = Input.nhapMaSinhVien();
        String maHP = Input.nhapMaHocPhan();
        String maHK = Input.nhapMaHocKy();
        double diemThanhPhan = Input.nhapDiemThanhPhan();
        double diemCuoiKy = Input.nhapDiemCuoiKy();
        
        // TỰ ĐỘNG TÍNH ĐIỂM VÀ XÁC ĐỊNH KẾT QUẢ
        double diemHe10 = dichVuTinhDiem.tinhDiemTongKet(diemThanhPhan, diemCuoiKy);
        double diemHe4 = dichVuTinhDiem.quyDoiThang4(diemHe10);
        String ketQua = dichVuTinhDiem.xacDinhKetQua(diemHe10, diemHe4);
        
        KetQuaHocTap kq = new KetQuaHocTap(maKQ, maSV, maHP, maHK, diemThanhPhan, diemCuoiKy, diemHe10, diemHe4, ketQua);
        
        if (quanLyHocVu.them(kq)) {
            System.out.println(">>> THEM KET QUA HOC TAP THANH CONG!");
            System.out.println(">>> Ket qua tu dong: " + ketQua + " (Diem he 10: " + diemHe10 + ", he 4: " + diemHe4 + ")");
        } else {
            System.out.println(">>> LOI: THEM KET QUA HOC TAP THAT BAI!");
        }
    }
    
    private static void suaKetQuaHocTap() {
        System.out.println("\n--- SUA KET QUA HOC TAP ---");
        String maKQ = Input.nhapMaKetQua();
        
        KetQuaHocTap kqCu = quanLyHocVu.timKiemTheoMa(maKQ);
        if (kqCu == null) {
            System.out.println(">>> KHONG TIM THAY KET QUA HOC TAP!");
            return;
        }
        
        System.out.println("Thong tin hien tai:");
        kqCu.hienThiKetQua();
        
        System.out.println("\nNhap thong tin moi:");
        String maSV = Input.nhapMaSinhVien();
        String maHP = Input.nhapMaHocPhan();
        String maHK = Input.nhapMaHocKy();
        double diemThanhPhan = Input.nhapDiemThanhPhan();
        double diemCuoiKy = Input.nhapDiemCuoiKy();
        
        // TỰ ĐỘNG TÍNH ĐIỂM VÀ XÁC ĐỊNH KẾT QUẢ
        double diemHe10 = dichVuTinhDiem.tinhDiemTongKet(diemThanhPhan, diemCuoiKy);
        double diemHe4 = dichVuTinhDiem.quyDoiThang4(diemHe10);
        String ketQua = dichVuTinhDiem.xacDinhKetQua(diemHe10, diemHe4);
        
        KetQuaHocTap kqMoi = new KetQuaHocTap(maKQ, maSV, maHP, maHK, diemThanhPhan, diemCuoiKy, diemHe10, diemHe4, ketQua);
        
        if (quanLyHocVu.sua(maKQ, kqMoi)) {
            System.out.println(">>> SUA KET QUA HOC TAP THANH CONG!");
            System.out.println(">>> Ket qua tu dong: " + ketQua + " (Diem he 10: " + diemHe10 + ", he 4: " + diemHe4 + ")");
        } else {
            System.out.println(">>> LOI: SUA KET QUA HOC TAP THAT BAI!");
        }
    }
    
    private static void xoaKetQuaHocTap() {
        System.out.println("\n--- XOA KET QUA HOC TAP ---");
        String maKQ = Input.nhapMaKetQua();
        
        if (quanLyHocVu.xoa(maKQ)) {
            System.out.println(">>> XOA KET QUA HOC TAP THANH CONG!");
        } else {
            System.out.println(">>> LOI: XOA KET QUA HOC TAP THAT BAI!");
        }
    }
    
    private static void xemBangDiemHocKy() {
        System.out.println("\n--- BANG DIEM HOC KY ---");
        String maSV = Input.nhapMaSinhVien();
        String maHK = Input.nhapMaHocKy();
        
        List<KetQuaHocTap> bangDiem = quanLyHocVu.layBangDiemTheoHocKy(maSV, maHK);
        
        if (bangDiem.isEmpty()) {
            System.out.println(">>> KHONG CO DU LIEU DIEM!");
            return;
        }
        
        System.out.println(">>> Bang diem hoc ky " + maHK + " cua sinh vien " + maSV);
        for (KetQuaHocTap kq : bangDiem) {
            kq.hienThiKetQua();
        }
        
        double gpaKy = dichVuTinhDiem.tinhGPA(bangDiem, quanLyHocPhan);
        System.out.println(">>> GPA hoc ky: " + String.format("%.2f", gpaKy));
    }
    
    private static void xemBangDiemToanKhoa() {
        System.out.println("\n--- BANG DIEM TOAN KHOA ---");
        String maSV = Input.nhapMaSinhVien();
        
        List<KetQuaHocTap> bangDiem = quanLyHocVu.layBangDiemToanKhoa(maSV);
        
        if (bangDiem.isEmpty()) {
            System.out.println(">>> KHONG CO DU LIEU DIEM!");
            return;
        }
        
        System.out.println(">>> Bang diem toan khoa cua sinh vien " + maSV);
        for (KetQuaHocTap kq : bangDiem) {
            kq.hienThiKetQua();
        }
        
        double gpaToanKhoa = dichVuTinhDiem.tinhGPA(bangDiem, quanLyHocPhan);
        System.out.println(">>> GPA toan khoa: " + String.format("%.2f", gpaToanKhoa));
    }
    
    private static void xemKetQuaHocKy() {
        System.out.println("\n--- KET QUA HOC KY ---");
        String maSV = Input.nhapMaSinhVien();
        String maHK = Input.nhapMaHocKy();
        
        quanLyHocVu.xemKetQuaHocKy(maSV, maHK);
    }
    
    // ==================== QUAN LY REN LUYEN ====================
    private static void menuQuanLyRenLuyen() {
        while (true) {
            System.out.println("\n=== QUAN LY REN LUYEN ===");
            System.out.println("1. Them hoat dong ngoai khoa");
            System.out.println("2. Danh sach hoat dong theo sinh vien");
            System.out.println("3. Cap nhat diem ren luyen");
            System.out.println("4. Xem ket qua ren luyen");
            System.out.println("0. Quay lai");
            
            int choice = Input.nhapSoNguyen("lua chon", 0, 4);
            
            switch (choice) {
                case 1:
                    themHoatDongNgoaiKhoa();
                    break;
                case 2:
                    danhSachHoatDongTheoSV();
                    break;
                case 3:
                    capNhatDiemRenLuyen();
                    break;
                case 4:
                    xemKetQuaRenLuyen();
                    break;
                case 0:
                    return;
            }
        }
    }
    
    private static void themHoatDongNgoaiKhoa() {
        System.out.println("\n--- THEM HOAT DONG NGOAI KHOA ---");
        
        String maHD = Input.nhapMaHoatDong();
        String maSV = Input.nhapMaSinhVien();
        String maHK = Input.nhapMaHocKy();
        String tenCLB = Input.nhapTenCLB();
        String viTri = Input.nhapViTri();
        int thoiGian = Input.nhapThoiGianThamGia();
        
        HoatDongNgoaiKhoa hd = new HoatDongNgoaiKhoa(maHD, maSV, maHK, tenCLB, viTri, thoiGian, 0);
        int diemCong = dichVuTinhDiem.tinhDiemCongHoatDong(hd);
        hd.setDiemCong(diemCong);
        
        if (quanLyRenLuyen.themHoatDong(hd)) {
            System.out.println(">>> THEM HOAT DONG THANH CONG! Diem cong: " + diemCong);
        } else {
            System.out.println(">>> LOI: THEM HOAT DONG THAT BAI!");
        }
    }
    
    private static void danhSachHoatDongTheoSV() {
        System.out.println("\n--- HOAT DONG NGOAI KHOA THEO SINH VIEN ---");
        String maSV = Input.nhapMaSinhVien();
        String maHK = Input.nhapMaHocKy();
        
        List<HoatDongNgoaiKhoa> dsHoatDong = quanLyRenLuyen.layDanhSachHoatDongTheoSV(maSV, maHK);
        
        if (dsHoatDong.isEmpty()) {
            System.out.println(">>> KHONG CO HOAT DONG NAO!");
            return;
        }
        
        System.out.println(">>> Danh sach hoat dong cua sinh vien " + maSV + " trong ky " + maHK);
        int tongDiem = 0;
        for (HoatDongNgoaiKhoa hd : dsHoatDong) {
            hd.hienThiChiTiet();
            tongDiem += hd.getDiemCong();
        }
        System.out.println(">>> Tong diem cong: " + tongDiem);
    }
    
    private static void capNhatDiemRenLuyen() {
        System.out.println("\n--- CAP NHAT DIEM REN LUYEN ---");
        String maSV = Input.nhapMaSinhVien();
        String maHK = Input.nhapMaHocKy();
        
        if (quanLyRenLuyen.capNhatDiemRenLuyen(maSV, maHK)) {
            System.out.println(">>> CAP NHAT DIEM REN LUYEN THANH CONG!");
        } else {
            System.out.println(">>> LOI: CAP NHAT DIEM REN LUYEN THAT BAI!");
        }
    }
    
    private static void xemKetQuaRenLuyen() {
        System.out.println("\n--- KET QUA REN LUYEN ---");
        String maSV = Input.nhapMaSinhVien();
        String maHK = Input.nhapMaHocKy();
        
        DiemRenLuyen drl = quanLyRenLuyen.ketQuaRenLuyenTheoKy(maSV, maHK);
        if (drl != null) {
            drl.hienThiKetQua();
        } else {
            System.out.println(">>> CHUA CO KET QUA REN LUYEN!");
        }
    }
    
    // ==================== THONG KE BAO CAO ====================
    private static void menuThongKeBaoCao() {
        while (true) {
            System.out.println("\n=== THONG KE VA BAO CAO ===");
            System.out.println("1. Bao cao ket qua sinh vien");
            System.out.println("2. Thong ke xep loai hoc luc");
            System.out.println("3. Danh sach canh bao hoc tap");
            System.out.println("4. Xuat bao cao ra file");
            System.out.println("0. Quay lai");
            
            int choice = Input.nhapSoNguyen("lua chon", 0, 4);
            
            switch (choice) {
                case 1:
                    baoCaoKetQuaSinhVien();
                    break;
                case 2:
                    thongKeXepLoaiHocLuc();
                    break;
                case 3:
                    danhSachCanhBaoHocTap();
                    break;
                case 4:
                    xuatBaoCaoRaFile();
                    break;
                case 0:
                    return;
            }
        }
    }
    
    private static void baoCaoKetQuaSinhVien() {
        System.out.println("\n--- BAO CAO KET QUA SINH VIEN ---");
        String maSV = Input.nhapMaSinhVien();
        
        String baoCao = baoCaoSinhVien.taoBaoCaoKetQua(maSV);
        System.out.println(baoCao);
    }
    
    private static void thongKeXepLoaiHocLuc() {
        System.out.println("\n--- THONG KE XEP LOAI HOC LUC ---");
        String maHK = Input.nhapMaHocKy();
        
        Map<String, Integer> thongKe = baoCaoSinhVien.thongKeXepLoai(maHK);
        
        System.out.println(">>> Thong ke xep loai hoc luc:");
        for (Map.Entry<String, Integer> entry : thongKe.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " sinh vien");
        }
    }
    
    private static void danhSachCanhBaoHocTap() {
        System.out.println("\n--- DANH SACH CANH BAO HOC TAP ---");
        List<SinhVien> dsCanhBao = baoCaoSinhVien.lietKeCanhBao();
        
        if (dsCanhBao.isEmpty()) {
            System.out.println(">>> KHONG CO SINH VIEN NAO BI CANH BAO!");
            return;
        }
        
        System.out.println(">>> Co " + dsCanhBao.size() + " sinh vien canh bao:");
        for (SinhVien sv : dsCanhBao) {
            System.out.println("Ma SV: " + sv.getMaSinhVien() + " | Ten: " + sv.getHoTen());
            System.out.println("GPA: " + String.format("%.2f", sv.getDiemTBTL()) + " | Khoa: " + sv.getKhoaHoc());
            System.out.println("-------------------");
        }
    }
    
    private static void xuatBaoCaoRaFile() {
        System.out.println("\n--- XUAT BAO CAO RA FILE ---");
        String maSV = Input.nhapMaSinhVien();
        String tenFile = Input.nhapTenFile();
        
        String noiDung = baoCaoSinhVien.taoBaoCaoKetQua(maSV);
        if (baoCaoSinhVien.xuatFileBaoCao(noiDung, tenFile)) {
            System.out.println(">>> XUAT BAO CAO THANH CONG!");
        } else {
            System.out.println(">>> LOI: XUAT BAO CAO THAT BAI!");
        }
    }
}
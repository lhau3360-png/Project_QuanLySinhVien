package com.mycompany.project_quanlysinhvien;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Input {
    private static Scanner scanner = new Scanner(System.in);

    // ---------------------- KIỂM TRA ĐỊNH DẠNG ĐƠN GIẢN -----------------------
    
    public static boolean kiemTraMaSinhVien(String maSV) {
        if (maSV == null || maSV.length() != 5) return false;
        if (!maSV.startsWith("SV")) return false;
        
        // Kiểm tra 3 ký tự cuối là số
        for (int i = 2; i < 5; i++) {
            char c = maSV.charAt(i);
            if (c < '0' || c > '9') return false;
        }
        return true;
    }
    
    public static boolean kiemTraMaHocPhan(String maHP) {
        if (maHP == null || maHP.length() != 5) return false;
        if (!maHP.startsWith("HP")) return false;
        
        for (int i = 2; i < 5; i++) {
            char c = maHP.charAt(i);
            if (c < '0' || c > '9') return false;
        }
        return true;
    }
    
    public static boolean kiemTraMaHocKy(String maHK) {
        if (maHK == null || maHK.length() != 7) return false;
        if (!maHK.startsWith("HK")) return false;
        
        // Ký tự thứ 3 phải là 1 hoặc 2
        char ky = maHK.charAt(2);
        if (ky != '1' && ky != '2') return false;
        
        // 4 ký tự cuối phải là số
        for (int i = 3; i < 7; i++) {
            char c = maHK.charAt(i);
            if (c < '0' || c > '9') return false;
        }
        return true;
    }
    
    public static boolean kiemTraMaKetQua(String maKQ) {
        if (maKQ == null || maKQ.length() != 5) return false;
        if (!maKQ.startsWith("KQ")) return false;
        
        for (int i = 2; i < 5; i++) {
            char c = maKQ.charAt(i);
            if (c < '0' || c > '9') return false;
        }
        return true;
    }
    
    public static boolean kiemTraMaDiemRL(String maDRL) {
        if (maDRL == null || maDRL.length() != 6) return false;
        if (!maDRL.startsWith("DRL")) return false;
        
        for (int i = 3; i < 6; i++) {
            char c = maDRL.charAt(i);
            if (c < '0' || c > '9') return false;
        }
        return true;
    }
    
    public static boolean kiemTraMaHoatDong(String maHD) {
        if (maHD == null || maHD.length() != 5) return false;
        if (!maHD.startsWith("HD")) return false;
        
        for (int i = 2; i < 5; i++) {
            char c = maHD.charAt(i);
            if (c < '0' || c > '9') return false;
        }
        return true;
    }
    
    public static boolean kiemTraCCCD(String cccd) {
        if (cccd == null || cccd.length() != 12) return false;
        
        for (int i = 0; i < 12; i++) {
            char c = cccd.charAt(i);
            if (c < '0' || c > '9') return false;
        }
        return true;
    }
    
    public static boolean kiemTraSoDienThoai(String sdt) {
        if (sdt == null || (sdt.length() != 10 && sdt.length() != 11)) return false;
        
        for (int i = 0; i < sdt.length(); i++) {
            char c = sdt.charAt(i);
            if (c < '0' || c > '9') return false;
        }
        return true;
    }
    
    public static boolean kiemTraEmail(String email) {
        if (email == null || email.isEmpty()) return false;
        
        // Kiểm tra có chứa @
        boolean coDauAt = false;
        boolean coDauCham = false;
        
        for (int i = 0; i < email.length(); i++) {
            char c = email.charAt(i);
            if (c == '@') {
                if (coDauAt) return false; // Chỉ 1 dấu @
                coDauAt = true;
            } else if (c == '.') {
                coDauCham = true;
            }
        }
        
        return coDauAt && coDauCham;
    }
    
    public static boolean kiemTraChuoiKhongTrong(String str) {
        return str != null && !str.trim().isEmpty();
    }
    
    public static boolean kiemTraSoDuong(int so) {
        return so > 0;
    }
    
    public static boolean kiemTraDiem(double diem, double min, double max) {
        return diem >= min && diem <= max;
    }
    
    // ---------------------- NHẬP DỮ LIỆU VỚI KIỂM TRA -----------------------
    
    public static String nhapMaSinhVien() {
        while (true) {
            System.out.print("Nhap ma sinh vien (SVxxx): ");
            String maSV = scanner.nextLine().trim();
            if (kiemTraMaSinhVien(maSV)) {
                return maSV;
            }
            System.out.println("LOI: Ma sinh vien phai co dang SVxxx (VD: SV001)");
        }
    }
    
    public static String nhapMaHocPhan() {
        while (true) {
            System.out.print("Nhap ma hoc phan (HPxxx): ");
            String maHP = scanner.nextLine().trim();
            if (kiemTraMaHocPhan(maHP)) {
                return maHP;
            }
            System.out.println("LOI: Ma hoc phan phai co dang HPxxx (VD: HP001)");
        }
    }
    
    public static String nhapMaHocKy() {
        while (true) {
            System.out.print("Nhap ma hoc ky (HK1xxxx/HK2xxxx): ");
            String maHK = scanner.nextLine().trim();
            if (kiemTraMaHocKy(maHK)) {
                return maHK;
            }
            System.out.println("LOI: Ma hoc ky phai co dang HK1xxxx hoac HK2xxxx (VD: HK12021)");
        }
    }
    
    public static String nhapMaKetQua() {
        while (true) {
            System.out.print("Nhap ma ket qua (KQxxx): ");
            String maKQ = scanner.nextLine().trim();
            if (kiemTraMaKetQua(maKQ)) {
                return maKQ;
            }
            System.out.println("LOI: Ma ket qua phai co dang KQxxx (VD: KQ001)");
        }
    }
    
    public static String nhapMaDiemRL() {
        while (true) {
            System.out.print("Nhap ma diem ren luyen (DRLxxx): ");
            String maDRL = scanner.nextLine().trim();
            if (kiemTraMaDiemRL(maDRL)) {
                return maDRL;
            }
            System.out.println("LOI: Ma diem RL phai co dang DRLxxx (VD: DRL001)");
        }
    }
    
    public static String nhapMaHoatDong() {
        while (true) {
            System.out.print("Nhap ma hoat dong (HDxxx): ");
            String maHD = scanner.nextLine().trim();
            if (kiemTraMaHoatDong(maHD)) {
                return maHD;
            }
            System.out.println("LOI: Ma hoat dong phai co dang HDxxx (VD: HD001)");
        }
    }
    
    public static String nhapHoTen() {
        while (true) {
            System.out.print("Nhap ho ten: ");
            String hoTen = scanner.nextLine().trim();
            if (kiemTraChuoiKhongTrong(hoTen)) {
                // Kiểm tra chỉ chứa chữ cái và khoảng trắng
                boolean hopLe = true;
                for (int i = 0; i < hoTen.length(); i++) {
                    char c = hoTen.charAt(i);
                    if (!Character.isLetter(c) && c != ' ') {
                        hopLe = false;
                        break;
                    }
                }
                if (hopLe) return hoTen;
            }
            System.out.println("LOI: Ho ten khong duoc de trong va chi chua chu cai");
        }
    }
    
    public static String nhapCCCD() {
        while (true) {
            System.out.print("Nhap CCCD (12 so): ");
            String cccd = scanner.nextLine().trim();
            if (kiemTraCCCD(cccd)) {
                return cccd;
            }
            System.out.println("LOI: CCCD phai co 12 chu so");
        }
    }
    
    public static LocalDate nhapNgaySinh() {
        while (true) {
            System.out.print("Nhap ngay sinh (yyyy-MM-dd): ");
            String ngayStr = scanner.nextLine().trim();
            try {
                LocalDate ngaySinh = LocalDate.parse(ngayStr, DateTimeFormatter.ISO_LOCAL_DATE);
                if (ngaySinh.isBefore(LocalDate.now())) {
                    return ngaySinh;
                }
                System.out.println("LOI: Ngay sinh phai truoc ngay hien tai");
            } catch (DateTimeParseException e) {
                System.out.println("LOI: Dinh dang ngay khong hop le (VD: 2003-01-15)");
            }
        }
    }
    
    // PHƯƠNG THỨC MỚI: Nhập ngày bắt đầu
    public static LocalDate nhapNgayBatDau() {
        while (true) {
            System.out.print("Nhap ngay bat dau (yyyy-MM-dd): ");
            String ngayStr = scanner.nextLine().trim();
            try {
                LocalDate ngayBatDau = LocalDate.parse(ngayStr, DateTimeFormatter.ISO_LOCAL_DATE);
                return ngayBatDau;
            } catch (DateTimeParseException e) {
                System.out.println("LOI: Dinh dang ngay khong hop le (VD: 2024-09-01)");
            }
        }
    }
    
    // PHƯƠNG THỨC MỚI: Nhập ngày kết thúc
    public static LocalDate nhapNgayKetThuc() {
        while (true) {
            System.out.print("Nhap ngay ket thuc (yyyy-MM-dd): ");
            String ngayStr = scanner.nextLine().trim();
            try {
                LocalDate ngayKetThuc = LocalDate.parse(ngayStr, DateTimeFormatter.ISO_LOCAL_DATE);
                return ngayKetThuc;
            } catch (DateTimeParseException e) {
                System.out.println("LOI: Dinh dang ngay khong hop le (VD: 2024-12-31)");
            }
        }
    }
    
    // PHƯƠNG THỨC MỚI: Nhập ngày kết thúc phải sau ngày bắt đầu
    public static LocalDate nhapNgayKetThucSauNgayBatDau(LocalDate ngayBatDau) {
        while (true) {
            System.out.print("Nhap ngay ket thuc (yyyy-MM-dd): ");
            String ngayStr = scanner.nextLine().trim();
            try {
                LocalDate ngayKetThuc = LocalDate.parse(ngayStr, DateTimeFormatter.ISO_LOCAL_DATE);
                if (ngayKetThuc.isAfter(ngayBatDau)) {
                    return ngayKetThuc;
                } else {
                    System.out.println("LOI: Ngay ket thuc phai sau ngay bat dau (" + ngayBatDau + ")");
                }
            } catch (DateTimeParseException e) {
                System.out.println("LOI: Dinh dang ngay khong hop le (VD: 2024-12-31)");
            }
        }
    }
    
    public static double nhapDiem(String tenDiem, double min, double max) {
        while (true) {
            System.out.print("Nhap " + tenDiem + " (" + min + " - " + max + "): ");
            try {
                double diem = Double.parseDouble(scanner.nextLine().trim());
                if (kiemTraDiem(diem, min, max)) {
                    return diem;
                }
                System.out.println("LOI: Diem phai tu " + min + " den " + max);
            } catch (NumberFormatException e) {
                System.out.println("LOI: Vui long nhap so hop le");
            }
        }
    }
    
    public static int nhapSoNguyen(String ten, int min, int max) {
        while (true) {
            System.out.print("Nhap " + ten + " (" + min + " - " + max + "): ");
            try {
                int so = Integer.parseInt(scanner.nextLine().trim());
                if (so >= min && so <= max) {
                    return so;
                }
                System.out.println("LOI: Phai tu " + min + " den " + max);
            } catch (NumberFormatException e) {
                System.out.println("LOI: Vui long nhap so nguyen hop le");
            }
        }
    }
    
    public static String nhapEmail() {
        while (true) {
            System.out.print("Nhap email: ");
            String email = scanner.nextLine().trim();
            if (kiemTraEmail(email)) {
                return email;
            }
            System.out.println("LOI: Email khong hop le (VD: example@domain.com)");
        }
    }
    
    public static String nhapSoDienThoai() {
        while (true) {
            System.out.print("Nhap so dien thoai (10-11 so): ");
            String sdt = scanner.nextLine().trim();
            if (kiemTraSoDienThoai(sdt)) {
                return sdt;
            }
            System.out.println("LOI: So dien thoai phai co 10-11 chu so");
        }
    }
    
    public static String nhapDiaChi() {
        while (true) {
            System.out.print("Nhap dia chi: ");
            String diaChi = scanner.nextLine().trim();
            if (kiemTraChuoiKhongTrong(diaChi)) {
                return diaChi;
            }
            System.out.println("LOI: Dia chi khong duoc de trong");
        }
    }
    
    public static String nhapKhoaHoc() {
        while (true) {
            System.out.print("Nhap khoa hoc: ");
            String khoa = scanner.nextLine().trim();
            if (kiemTraChuoiKhongTrong(khoa)) {
                return khoa;
            }
            System.out.println("LOI: Khoa hoc khong duoc de trong");
        }
    }
    
    public static int nhapNamHoc() {
        return nhapSoNguyen("nam hoc", 2000, 2030);
    }
    
    public static String nhapTinhTrang() {
        while (true) {
            System.out.print("Nhap tinh trang (1-Dang hoc, 2-Bao luu, 3-Da tot nghiep): ");
            String luaChon = scanner.nextLine().trim();
            switch (luaChon) {
                case "1": return "Đang học";
                case "2": return "Bảo lưu";
                case "3": return "Đã tốt nghiệp";
                default: System.out.println("LOI: Chi nhap 1, 2 hoac 3");
            }
        }
    }
    
    public static boolean nhapBoolean(String message) {
        while (true) {
            System.out.print(message + " (1-true, 0-false): ");
            String input = scanner.nextLine().trim();
            if (input.equals("1")) return true;
            if (input.equals("0")) return false;
            System.out.println("LOI: Chi nhap 1 hoac 0");
        }
    }
    
    public static String nhapTenHocPhan() {
        while (true) {
            System.out.print("Nhap ten hoc phan: ");
            String ten = scanner.nextLine().trim();
            if (kiemTraChuoiKhongTrong(ten)) {
                return ten;
            }
            System.out.println("LOI: Ten hoc phan khong duoc de trong");
        }
    }
    
    public static int nhapSoTinChi() {
        return nhapSoNguyen("so tin chi", 1, 5);
    }
    
    public static String nhapKhoaQuanLy() {
        while (true) {
            System.out.print("Nhap khoa quan ly: ");
            String khoa = scanner.nextLine().trim();
            if (kiemTraChuoiKhongTrong(khoa)) {
                return khoa;
            }
            System.out.println("LOI: Khoa quan ly khong duoc de trong");
        }
    }
    
    public static String nhapKetQua() {
        while (true) {
            System.out.print("Nhap ket qua (1-Dat, 2-Khong dat): ");
            String luaChon = scanner.nextLine().trim();
            if (luaChon.equals("1")) return "Đạt";
            if (luaChon.equals("2")) return "Không đạt";
            System.out.println("LOI: Chi nhap 1 hoac 2");
        }
    }
    
    public static String nhapTenCLB() {
        while (true) {
            System.out.print("Nhap ten CLB/hoat dong: ");
            String ten = scanner.nextLine().trim();
            if (kiemTraChuoiKhongTrong(ten)) {
                return ten;
            }
            System.out.println("LOI: Ten khong duoc de trong");
        }
    }
    
    public static String nhapViTri() {
        while (true) {
            System.out.print("Nhap vi tri: ");
            String viTri = scanner.nextLine().trim();
            if (kiemTraChuoiKhongTrong(viTri)) {
                return viTri;
            }
            System.out.println("LOI: Vi tri khong duoc de trong");
        }
    }
    
    public static int nhapThoiGianThamGia() {
        return nhapSoNguyen("thoi gian tham gia (thang)", 1, 36);
    }
    
    public static String nhapXepLoai() {
        while (true) {
            System.out.print("Nhap xep loai (1-Xuat sac, 2-Tot, 3-Kha, 4-Trung binh, 5-Yeu): ");
            String luaChon = scanner.nextLine().trim();
            switch (luaChon) {
                case "1": return "Xuất sắc";
                case "2": return "Tốt";
                case "3": return "Khá";
                case "4": return "Trung bình";
                case "5": return "Yếu";
                default: System.out.println("LOI: Chi nhap tu 1 den 5");
            }
        }
    }
    
    // ==================== PHƯƠNG THỨC MỚI CHO HỌC VỤ ====================
    
    public static double nhapDiemThanhPhan() {
        return nhapDiem("diem thanh phan", 0, 10);
    }
    
    public static double nhapDiemCuoiKy() {
        return nhapDiem("diem cuoi ky", 0, 10);
    }
    
    public static String nhapMaKetQuaHocTap() {
        while (true) {
            System.out.print("Nhap ma ket qua hoc tap: ");
            String maKQ = scanner.nextLine().trim();
            if (kiemTraChuoiKhongTrong(maKQ)) {
                return maKQ;
            }
            System.out.println("LOI: Ma ket qua khong duoc de trong");
        }
    }
    
    // ==================== PHƯƠNG THỨC MỚI CHO RÈN LUYỆN ====================
    
    public static int nhapTongDiemRenLuyen() {
        return nhapSoNguyen("tong diem ren luyen", 0, 100);
    }
    
    public static boolean nhapLaKetQuaCuoiCung() {
        return nhapBoolean("La ket qua cuoi cung");
    }
    
    public static int nhapDiemCong() {
        return nhapSoNguyen("diem cong", 0, 100);
    }
    
    // ==================== PHƯƠNG THỨC MỚI CHO BÁO CÁO ====================
    
    public static String nhapTenFile() {
        while (true) {
            System.out.print("Nhap ten file (khong can .txt): ");
            String tenFile = scanner.nextLine().trim();
            if (kiemTraChuoiKhongTrong(tenFile)) {
                // Kiểm tra tên file hợp lệ
                boolean hopLe = true;
                for (int i = 0; i < tenFile.length(); i++) {
                    char c = tenFile.charAt(i);
                    if (!Character.isLetterOrDigit(c) && c != '_' && c != '-') {
                        hopLe = false;
                        break;
                    }
                }
                if (hopLe) return tenFile;
            }
            System.out.println("LOI: Ten file khong hop le (chi chua chu, so, _, -)");
        }
    }
    
    public static String nhapLoaiBaoCao() {
        while (true) {
            System.out.print("Nhap loai bao cao (1-Ket qua, 2-Thong ke, 3-Can bao): ");
            String luaChon = scanner.nextLine().trim();
            switch (luaChon) {
                case "1": return "ket_qua";
                case "2": return "thong_ke";
                case "3": return "canh_bao";
                default: System.out.println("LOI: Chi nhap 1, 2 hoac 3");
            }
        }
    }
    
    // ==================== PHƯƠNG THỨC ĐA NĂNG ====================
    
    public static String nhapChuoi(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }
    
    public static int nhapLuaChonMenu(String message, int min, int max) {
        return nhapSoNguyen(message, min, max);
    }
}
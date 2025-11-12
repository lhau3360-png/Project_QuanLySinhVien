package com.mycompany.project_quanlysinhvien;

public class HoatDongNgoaiKhoa {
    
    // Thuộc tính dùng làm Khóa Chính
    private String maHoatDong; 

    // Mã tham chiếu (Association Key)
    private String maSinhVien; 
    private String maHocKy;
    
    // Thông tin hoạt động
    private String tenCLB;
    private String viTri; // Ví dụ: "Thành viên", "Trưởng nhóm", "Ban chủ nhiệm"
    private int thoiGianThamGia; // Ví dụ: tính bằng tháng hoặc giờ
    
    // Kết quả tính toán
    private int diemCong; 

    // Constructor đầy đủ - ĐÃ THÊM MAHOCKY
    public HoatDongNgoaiKhoa(String maHoatDong, String maSinhVien, String maHocKy, String tenCLB, String viTri, int thoiGianThamGia, int diemCong) {
        this.maHoatDong = maHoatDong;
        this.maSinhVien = maSinhVien;
        this.maHocKy = maHocKy;
        this.tenCLB = tenCLB;
        this.viTri = viTri;
        this.thoiGianThamGia = thoiGianThamGia;
        this.diemCong = diemCong;
    }
    
    // Constructor không có điểm cộng (để tính tự động)
    public HoatDongNgoaiKhoa(String maHoatDong, String maSinhVien, String maHocKy, String tenCLB, String viTri, int thoiGianThamGia) {
        this(maHoatDong, maSinhVien, maHocKy, tenCLB, viTri, thoiGianThamGia, 0);
    }
    
    // ------------------- LOGIC & HIỂN THỊ --------------------

    public void hienThiChiTiet() {
        System.out.println("Hoat dong: " + tenCLB + " | Vi tri: " + viTri + 
                           " | Thoi gian: " + thoiGianThamGia + " thang | Diem cong: " + diemCong);
    }
    
    // ------------------- GETTER & SETTER --------------------

    public String getMaHoatDong() { return maHoatDong; }
    public void setMaHoatDong(String maHoatDong) { this.maHoatDong = maHoatDong; }

    public String getMaSinhVien() { return maSinhVien; }
    public void setMaSinhVien(String maSinhVien) { this.maSinhVien = maSinhVien; }

    public String getTenCLB() { return tenCLB; }
    public void setTenCLB(String tenCLB) { this.tenCLB = tenCLB; }

    public String getViTri() { return viTri; }
    public void setViTri(String viTri) { this.viTri = viTri; }

    public int getThoiGianThamGia() { return thoiGianThamGia; }
    public void setThoiGianThamGia(int thoiGianThamGia) { this.thoiGianThamGia = thoiGianThamGia; }

    public int getDiemCong() { return diemCong; }
    public void setDiemCong(int diemCong) { this.diemCong = diemCong; }

    public String getMaHocKy() { return maHocKy; }
    public void setMaHocKy(String maHocKy) { this.maHocKy = maHocKy; }
}
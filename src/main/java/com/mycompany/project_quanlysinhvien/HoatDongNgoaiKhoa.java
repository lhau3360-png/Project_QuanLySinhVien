package com.mycompany.project_quanlysinhvien;

public class HoatDongNgoaiKhoa {
    
    private String maHoatDong; 
    private String maSinhVien; 
    private String maHocKy;
    private String tenCLB;
    private String viTri;
    private int thoiGianThamGia;
    private int diemCong;

    public HoatDongNgoaiKhoa(String maHoatDong, String maSinhVien, String maHocKy, 
                            String tenCLB, String viTri, int thoiGianThamGia, int diemCong) {
        this.maHoatDong = maHoatDong;
        this.maSinhVien = maSinhVien;
        this.maHocKy = maHocKy;
        this.tenCLB = tenCLB;
        this.viTri = viTri;
        this.thoiGianThamGia = thoiGianThamGia;
        this.diemCong = diemCong;
    }
    
    public void hienThiChiTiet() {
        System.out.println("Hoat dong: " + tenCLB + " | Vi tri: " + viTri + 
                           " | Thoi gian: " + thoiGianThamGia + " thang | Diem cong: " + diemCong);
    }
    
    public String getMaHoatDong() { return maHoatDong; }
    public void setMaHoatDong(String maHoatDong) { this.maHoatDong = maHoatDong; }

    public String getMaSinhVien() { return maSinhVien; }
    public void setMaSinhVien(String maSinhVien) { this.maSinhVien = maSinhVien; }

    public String getMaHocKy() { return maHocKy; }
    public void setMaHocKy(String maHocKy) { this.maHocKy = maHocKy; }

    public String getTenCLB() { return tenCLB; }
    public void setTenCLB(String tenCLB) { this.tenCLB = tenCLB; }

    public String getViTri() { return viTri; }
    public void setViTri(String viTri) { this.viTri = viTri; }

    public int getThoiGianThamGia() { return thoiGianThamGia; }
    public void setThoiGianThamGia(int thoiGianThamGia) { this.thoiGianThamGia = thoiGianThamGia; }

    public int getDiemCong() { return diemCong; }
    public void setDiemCong(int diemCong) { this.diemCong = diemCong; }
}
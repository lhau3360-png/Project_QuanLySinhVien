package com.mycompany.project_quanlysinhvien;

public class KetQuaHocTap {
    private String maKetQua;
    private String maSinhVien;
    private String maHocPhan;
    private String maHocKy;
    private double diemThanhPhan;
    private double diemCuoiKy;
    private double diemHe10;
    private double diemHe4;
    private String ketQua;

    // Constructor đầy đủ
    public KetQuaHocTap(String maKetQua, String maSinhVien, String maHocPhan, String maHocKy, 
                        double diemThanhPhan, double diemCuoiKy, double diemHe10, 
                        double diemHe4, String ketQua) {
        this.maKetQua = maKetQua;
        this.maSinhVien = maSinhVien;
        this.maHocPhan = maHocPhan;
        this.maHocKy = maHocKy;
        this.diemThanhPhan = diemThanhPhan;
        this.diemCuoiKy = diemCuoiKy;
        this.diemHe10 = diemHe10;
        this.diemHe4 = diemHe4;
        this.ketQua = ketQua;
    }
    
    // THÊM CONSTRUCTOR KHÔNG THAM SỐ cho Gson
    public KetQuaHocTap() {
        // Constructor mặc định cho Gson
    }
    
    // Phương thức hiển thị
    public void hienThiKetQua() {
        System.out.println("Hoc phan: " + maHocPhan + " | Diem 10: " + String.format("%.1f", diemHe10) + " | Điểm 4: " + diemHe4);
    }

    public String getMaKetQua() { return maKetQua; }
    public void setMaKetQua(String makq) { this.maKetQua = makq; }
    
    public String getMaSinhVien() { return maSinhVien; }
    public void setMaSinhVien(String maSinhVien) { this.maSinhVien = maSinhVien; }

    public String getMaHocPhan() { return maHocPhan; }
    public void setMaHocPhan(String maHocPhan) { this.maHocPhan = maHocPhan; }

    public String getMaHocKy() { return maHocKy; }
    public void setMaHocKy(String maHocKy) { this.maHocKy = maHocKy; }

    public double getDiemThanhPhan() { return diemThanhPhan; }
    public void setDiemThanhPhan(double diemThanhPhan) { this.diemThanhPhan = diemThanhPhan; }

    public double getDiemCuoiKy() { return diemCuoiKy; }
    public void setDiemCuoiKy(double diemCuoiKy) { this.diemCuoiKy = diemCuoiKy; }

    public double getDiemHe10() { return diemHe10; }
    public void setDiemHe10(double diemHe10) { this.diemHe10 = diemHe10; }

    public double getDiemHe4() { return diemHe4; }
    public void setDiemHe4(double diemHe4) { this.diemHe4 = diemHe4; }

    public String getKetQua() { return ketQua; }
    public void setKetQua(String ketQua) { this.ketQua = ketQua; }
}
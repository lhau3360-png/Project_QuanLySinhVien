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

public class SinhVien extends Nguoi {
    private String maSinhVien;
    private String khoaHoc;
    private int namNhapHoc;
    private double diemTBTL; 
    private int tongTinChiTichLuy;
    private String tinhTrang;
    // Constructor
    public SinhVien(String CCCD, String hoTen, LocalDate ngaySinh, String diaChi, String soDienThoai, String email,String maSinhVien, String khoaHoc, int namNhapHoc, double diemTBTL, int tongTinChiTichLuy, String tinhTrang) {
        super(CCCD, hoTen, ngaySinh, diaChi, soDienThoai, email);
        this.maSinhVien = maSinhVien;
        this.khoaHoc = khoaHoc;
        this.namNhapHoc = namNhapHoc;
        this.diemTBTL = diemTBTL;
        this.tongTinChiTichLuy = tongTinChiTichLuy;
        this.tinhTrang = tinhTrang;
    }
    
    // Ghi đè
    @Override
    public void hienThiThongTinChuyenBiet() {
        System.out.println("--- Ho so sinh vien ---");
        super.hienThiThongTinCoBan();
        System.out.println("Ma SV: " + this.getMaSinhVien() + " | Khoa:"  + this.getKhoaHoc()); 
        System.out.println("Nhap hoc: " + this.getNamNhapHoc() + "| Tinh trang:" + this.getTinhTrang());
        System.out.println("GPA tich luy: " + String.format("%.2f", this.getDiemTBTL()) + " | Tin chi: " + this.getTongTinChiTichLuy());
    }
    
    public boolean kiemTraCanhBaoHocTap() {
        return this.diemTBTL < 2.0; 
    }
    
    public String getMaSinhVien(){
        return maSinhVien;
    }
    public void setMaSinhVien(String mssv){
        this.maSinhVien = mssv;
    }
    
    public String getKhoaHoc() { 
        return khoaHoc; 
    }
    public void setKhoaHoc(String khoaHoc) { 
        this.khoaHoc = khoaHoc; 
    }

    public int getNamNhapHoc() { 
        return namNhapHoc; 
    }
    public void setNamNhapHoc(int namNhapHoc) { 
        this.namNhapHoc = namNhapHoc; 
    }

    public double getDiemTBTL() { 
        return diemTBTL; 
    }
    public void setDiemTBTL(double diemTBTL) { 
        this.diemTBTL = diemTBTL; 
    }

    public int getTongTinChiTichLuy() { 
        return tongTinChiTichLuy; 
    }
    public void setTongTinChiTichLuy(int tongTinChiTichLuy) { 
        this.tongTinChiTichLuy = tongTinChiTichLuy; 
    }
    
    public String getTinhTrang() { 
        return tinhTrang; 
    }
    public void setTinhTrang(String tinhTrang) { 
        this.tinhTrang = tinhTrang; 
    }
    
}

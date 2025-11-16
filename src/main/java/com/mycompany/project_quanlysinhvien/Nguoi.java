/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.project_quanlysinhvien;

/**
 *
 * @author LENOVO
 */
import java.time.LocalDate;

public abstract class Nguoi {
    private String CCCD;
    private String hoTen;
    protected LocalDate ngaySinh;
    protected String diaChi;
    protected String soDienThoai;
    protected String email;
    // Constructor
    public Nguoi(String CCCD, String hoTen, LocalDate ngaySinh, String diaChi, String soDienThoai, String email) {
        this.CCCD = CCCD;
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.diaChi = diaChi;
        this.soDienThoai = soDienThoai;
        this.email = email;
    }
    public void hienThiThongTinCoBan() {
        System.out.println("So can cuoc cong dan: " + getCCCD() + " | Ten: " + getHoTen());
        System.out.println("Dia chi: " + getDiaChi());
        System.out.println("Lien he: SDT: " + getSoDienThoai() + " | Email: " + getEmail());
    }
    // Hàm kế thừa
    public abstract void hienThiThongTinChuyenBiet();
    
    public String getCCCD() {
        return CCCD;
    }
    public String getHoTen() {
        return hoTen;
    }
    public LocalDate getNgaySinh() {
        return ngaySinh;
    }
    public String getDiaChi() {
        return diaChi;
    }
    public String getSoDienThoai() {
        return soDienThoai;
    }
    public String getEmail() {
        return email;
    }  
    
    public void setCCCD(String CCCD) {
        this.CCCD = CCCD;
    }
    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }
    public void setNgaySinh(LocalDate ngaySinh) {
        this.ngaySinh = ngaySinh;
    }
    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }
    public void setSoDienThoai(String soDienThoai) {
        this.soDienThoai = soDienThoai;
    }
    public void setEmail(String email) {
        this.email = email;
    }
}

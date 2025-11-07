/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.project_quanlysinhvien;

/**
 *
 * @author LENOVO
 */
public class HocPhan {
    
    private String maHocPhan; 
    private String tenHocPhan; 
    private int soTinChi;
    private String khoaQuanLy;
    private boolean laMonBatBuoc; 

    // Constructor đầy đủ
    public HocPhan(String maHocPhan, String tenHocPhan, int soTinChi, String khoaQuanLy, boolean laMonBatBuoc) {
        this.maHocPhan = maHocPhan;
        this.tenHocPhan = tenHocPhan;
        this.soTinChi = soTinChi;
        this.khoaQuanLy = khoaQuanLy;
        this.laMonBatBuoc = laMonBatBuoc;
    }

    // Phương thức hiển thị chi tiết (ví dụ)
    public void hienThiChiTiet() {
        System.out.println("Mã HP: " + this.getMaHocPhan() + " | Tên: " + this.getTenHocPhan() + " | TC: " + this.getSoTinChi());
    }

    public String getMaHocPhan() { 
        return maHocPhan; 
    }
    public void setMaHocPhan(String maHocPhan) { 
        this.maHocPhan = maHocPhan; 
    }

    public String getTenHocPhan() { 
        return tenHocPhan; 
    }
    public void setTenHocPhan(String tenHocPhan) { 
        this.tenHocPhan = tenHocPhan; 
    }

    public int getSoTinChi() { 
        return soTinChi; 
    }
    public void setSoTinChi(int soTinChi) { 
        this.soTinChi = soTinChi; 
    }

    public String getKhoaQuanLy() { 
        return khoaQuanLy; 
    }
    public void setKhoaQuanLy(String khoaQuanLy) { 
        this.khoaQuanLy = khoaQuanLy; 
    }

    public boolean isLaMonBatBuoc() { 
        return laMonBatBuoc; 
    }
    public void setLaMonBatBuoc(boolean laMonBatBuoc) { 
        this.laMonBatBuoc = laMonBatBuoc; 
    }
}
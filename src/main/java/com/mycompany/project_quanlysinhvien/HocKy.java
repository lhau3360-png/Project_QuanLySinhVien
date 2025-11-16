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

public class HocKy {
    
    private String maHocKy;
    private int namHoc;
    private int sttHocKy; 
    private LocalDate ngayBatDau;
    private LocalDate ngayKetThuc;

        // Constructor 
    public HocKy(String maHocKy, int namHoc, int sttHocKy, LocalDate ngayBatDau, LocalDate ngayKetThuc) {
        this.maHocKy = maHocKy;
        this.namHoc = namHoc;
        this.sttHocKy = sttHocKy;
        this.ngayBatDau = ngayBatDau;
        this.ngayKetThuc = ngayKetThuc;
    }

    // Phương thức logic mới: Kiểm tra Học kỳ đã kết thúc chưa
    public boolean daKetThuc() {
        // Học kỳ được coi là kết thúc nếu ngày kết thúc đã qua ngày hiện tại
        return LocalDate.now().isAfter(ngayKetThuc); 
    }
    
    // Phương thức logic mới: Kiểm tra đang diễn ra
    public boolean dangDienRa() {
        LocalDate homNay = LocalDate.now();
        // Đang diễn ra nếu hôm nay nằm giữa ngày bắt đầu và ngày kết thúc (bao gồm cả biên)
        return !homNay.isBefore(ngayBatDau) && !homNay.isAfter(ngayKetThuc); 
    }
        public String getMaHocKy() { 
        return maHocKy; 
    }
    public void setMaHocKy(String maHocKy) { 
        this.maHocKy = maHocKy; 
    }

    public int getNamHoc() { 
        return namHoc; 
    }
    public void setNamHoc(int namHoc) { 
        this.namHoc = namHoc; 
    }

    public int getSttHocKy() { 
        return sttHocKy; 
    }
    public void setSttHocKy(int sttHocKy) { 
        this.sttHocKy = sttHocKy; 
    }

    public LocalDate getNgayBatDau() { 
        return ngayBatDau; 
    }
    public void setNgayBatDau(LocalDate ngayBatDau) { 
        this.ngayBatDau = ngayBatDau; 
    }

    public LocalDate getNgayKetThuc() { 
        return ngayKetThuc; 
    }
    public void setNgayKetThuc(LocalDate ngayKetThuc) { 
        this.ngayKetThuc = ngayKetThuc; 
    }
}
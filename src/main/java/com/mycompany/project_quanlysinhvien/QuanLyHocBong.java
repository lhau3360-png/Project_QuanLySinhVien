/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.project_quanlysinhvien;

/**
 *
 * @author LENOVO
 */
import java.util.ArrayList;
import java.util.List;

public class QuanLyHocBong implements IQuanLy<HocBong> {
    
    private List<HocBong> danhSachHocBong;
    private XuLyDuLieu xuLyDuLieu;
    private QuanLySinhVien quanLySinhVien; 
    private final String TEN_FILE = "hocbong_data";

    // Constructor: Nhận các lớp phụ thuộc
    public QuanLyHocBong(XuLyDuLieu xuLyDuLieu, QuanLySinhVien quanLySinhVien) {
        this.xuLyDuLieu = xuLyDuLieu;
        this.quanLySinhVien = quanLySinhVien;
        
        // Tải dữ liệu
        this.danhSachHocBong = (List<HocBong>) xuLyDuLieu.docDuLieu(TEN_FILE, HocBong.class);
        if (this.danhSachHocBong == null) this.danhSachHocBong = new ArrayList<>();
    }
    
    private void luuDuLieu() {
        xuLyDuLieu.luuDuLieu(danhSachHocBong, TEN_FILE);
    }

    // ---------------------- TRIỂN KHAI CRUD -----------------------
    
    @Override
    public boolean them(HocBong hb) {
        if (timKiemTheoMa(hb.getMaHocBong()) != null) return false;
        
        // Kiểm tra tồn tại SV trước khi thêm
        if (quanLySinhVien.timKiemTheoMa(hb.getMaSinhVien()) == null) {
            System.err.println("Loi: Khong tim thay sinh vien.");
            return false;
        }
        danhSachHocBong.add(hb);
        luuDuLieu();
        return true;
    }
    
    @Override public boolean sua(String maHB, HocBong hbMoi) { 
        // Logic sửa chữa chi tiết (Giống QuanLyHocPhan)
        return false;
    }
    
    @Override public boolean xoa(String maHB) { 
        // Logic xóa chi tiết (Giống QuanLyHocPhan)
        return false;
    }

    @Override
    public HocBong timKiemTheoMa(String maHB) {
        for (HocBong hb : danhSachHocBong) {
            if (hb.getMaHocBong().equalsIgnoreCase(maHB)) {
                return hb;
            }
        }
        return null;
    }
    
    @Override
    public List<HocBong> layDanhSach() {
        return danhSachHocBong;
    }

    // ---------------------- NGHIỆP VỤ RIÊNG -----------------------
    
    /**
     * Tính tổng giá trị học bổng đã cấp cho một sinh viên.
     */
    public double tinhTongGiaTriHocBong(String maSV) {
        double tongGiaTri = 0;
        for (HocBong hb : danhSachHocBong) {
            if (hb.getMaSinhVien().equalsIgnoreCase(maSV)) {
                tongGiaTri += hb.getGiaTri();
            }
        }
        return tongGiaTri;
    }
}

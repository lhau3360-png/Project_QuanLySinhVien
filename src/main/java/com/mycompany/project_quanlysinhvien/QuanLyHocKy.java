package com.mycompany.project_quanlysinhvien;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class QuanLyHocKy implements IQuanLy<HocKy> {
    
    private List<HocKy> danhSachHocKy;
    private XuLyDuLieu xuLyDuLieu;
    private final String TEN_FILE = "hocky_data"; 

    public QuanLyHocKy(XuLyDuLieu xuLyDuLieu) {
        this.xuLyDuLieu = xuLyDuLieu;
        // Tải dữ liệu, ép kiểu (cast) sang List<HocKy>
        this.danhSachHocKy = (List<HocKy>) xuLyDuLieu.docDuLieu(TEN_FILE, HocKy.class);
        if (this.danhSachHocKy == null) {
            this.danhSachHocKy = new ArrayList<>();
        }
    }
    
    private void luuDuLieu() {
        xuLyDuLieu.luuDuLieu(danhSachHocKy, TEN_FILE);
    }
    
    // ------------------- TRIỂN KHAI CRUD --------------------

    @Override
    public boolean them(HocKy hk) {
        // Kiểm tra ngày kết thúc phải lớn hơn ngày bắt đầu
        if (!hk.getNgayKetThuc().isAfter(hk.getNgayBatDau())) {
            System.out.println("Loi: Ngay ket thuc phai lon hon ngay bat dau.");
            return false;
        }
        
        HocKy hkCuoi = layHocKyHienTai(); 

        if (hkCuoi != null && !hk.getNgayBatDau().isAfter(hkCuoi.getNgayKetThuc())) {
            System.out.println("Loi: Ngay bat dau cua ky moi phai sau ngay ket thuc cua ky cuoi cung (" + hkCuoi.getMaHocKy() + ").");
            return false;
        }
        if (timKiemTheoMa(hk.getMaHocKy()) != null) {
            System.out.println("Loi: ma hoc ky da ton tai.");
            return false;
        }
        danhSachHocKy.add(hk);
        luuDuLieu();
        return true;
    }
    
    @Override
    public boolean sua(String maHK, HocKy hkMoi) {
        // Kiểm tra ngày kết thúc phải lớn hơn ngày bắt đầu
        if (!hkMoi.getNgayKetThuc().isAfter(hkMoi.getNgayBatDau())) {
            System.out.println("Loi: Ngay ket thuc phai lon hon ngay bat dau.");
            return false;
        }
        
        HocKy hk = timKiemTheoMa(maHK);
        if (hk.daKetThuc()) {
            System.out.println("Loi: Khong the sua. Hoc ky " + hk.getMaHocKy() + " da ket thuc.");
                return false;
        }
        for (int i = 0; i < danhSachHocKy.size(); i++) {
            if (danhSachHocKy.get(i).getMaHocKy().equalsIgnoreCase(maHK)) {
                hkMoi.setMaHocKy(maHK); 
                danhSachHocKy.set(i, hkMoi); 
                luuDuLieu();
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean xoa(String maHK) {
        HocKy hk = timKiemTheoMa(maHK);
        if (hk.daKetThuc()) {
            System.out.println("Loi: Khong the xoa. Hoc ky " + hk.getMaHocKy() + " da ket thuc.");
            return false;
        }
        if (hk != null) {
            danhSachHocKy.remove(hk);
            luuDuLieu();
            return true;
        }
        return false;
    }

    @Override
    public HocKy timKiemTheoMa(String maHK) {
        for (HocKy hk : danhSachHocKy) {
            if (hk.getMaHocKy().equalsIgnoreCase(maHK)) {
                return hk;
            }
        }
        return null;
    }
    
    @Override
    public List<HocKy> layDanhSach() {
        return danhSachHocKy;
    }

    // ------------------- NGHIỆP VỤ RIÊNG --------------------

    /**
     * Tìm Học kỳ đang diễn ra hiện tại dựa trên ngày hệ thống.
     */
    public HocKy layHocKyHienTai() {
        for(HocKy hk : danhSachHocKy) {
            if(hk.dangDienRa()) { // Sử dụng logic đã thêm trong HocKy.java
                return hk;
            }
        }
        return null; 
    }
    
    /**
     * Lấy danh sách các học kỳ đã kết thúc.
     */
    public List<HocKy> layDanhSachHocKyDaKetThuc() {
        List<HocKy> daKetThuc = new ArrayList<>();
        for(HocKy hk : danhSachHocKy) {
            if(hk.daKetThuc()) {
                daKetThuc.add(hk);
            }
        }
        return daKetThuc;
    }
}
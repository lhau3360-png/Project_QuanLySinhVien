package com.mycompany.project_quanlysinhvien;

import java.util.ArrayList;
import java.util.List;

public class QuanLyTaiChinh {
    
    private List<GiaoDichHocPhi> danhSachGiaoDich;
    private final String TEN_FILE = "giaodichhocphi_data";
    
    private XuLyDuLieu xuLyDuLieu;
    private QuanLySinhVien quanLySinhVien; 

    public QuanLyTaiChinh(XuLyDuLieu xuLyDuLieu, QuanLySinhVien quanLySinhVien) {
        this.xuLyDuLieu = xuLyDuLieu;
        this.quanLySinhVien = quanLySinhVien;
        
        this.danhSachGiaoDich = (List<GiaoDichHocPhi>) xuLyDuLieu.docDuLieu(TEN_FILE, GiaoDichHocPhi.class);
        if (this.danhSachGiaoDich == null) {
            this.danhSachGiaoDich = new ArrayList<>();
        }
    }
    
    private void luuDuLieu() {
        xuLyDuLieu.luuDuLieu(danhSachGiaoDich, TEN_FILE);
    }

    // ---------------------- CRUD GIAO DỊCH -----------------------
    
    public boolean themGiaoDich(GiaoDichHocPhi giaoDich) {
        if (quanLySinhVien.timKiemTheoMa(giaoDich.getMaSinhVien()) != null) {
            danhSachGiaoDich.add(giaoDich);
            luuDuLieu();
            return true;
        }
        return false;
    }
    
    public boolean suaGiaoDich(String maGD, GiaoDichHocPhi giaoDichMoi) {
        for (int i = 0; i < danhSachGiaoDich.size(); i++) {
            if (danhSachGiaoDich.get(i).getMaGiaoDich().equalsIgnoreCase(maGD)) {
                giaoDichMoi.setMaGiaoDich(maGD);
                danhSachGiaoDich.set(i, giaoDichMoi);
                luuDuLieu();
                return true;
            }
        }
        return false;
    }
    
    public boolean xoaGiaoDich(String maGD) {
        for (int i = 0; i < danhSachGiaoDich.size(); i++) {
            if (danhSachGiaoDich.get(i).getMaGiaoDich().equalsIgnoreCase(maGD)) {
                danhSachGiaoDich.remove(i);
                luuDuLieu();
                return true;
            }
        }
        return false;
    }
    
    public List<GiaoDichHocPhi> layGiaoDichTheoSV(String maSV, String maHK) {
        List<GiaoDichHocPhi> ketQua = new ArrayList<>();
        for (GiaoDichHocPhi gd : danhSachGiaoDich) {
            if (gd.getMaSinhVien().equalsIgnoreCase(maSV) && 
                (maHK == null || gd.getMaHocKy().equalsIgnoreCase(maHK))) {
                ketQua.add(gd);
            }
        }
        return ketQua;
    }
    
    public List<GiaoDichHocPhi> layTatCaGiaoDich() {
        return danhSachGiaoDich;
    }
    
    public double tinhCongNoHocPhi(String maSV, String maHK) {
        double tongCongNo = 0;
        
        for (GiaoDichHocPhi gd : danhSachGiaoDich) {
            if (gd.getMaSinhVien().equalsIgnoreCase(maSV) && gd.getMaHocKy().equalsIgnoreCase(maHK)) {
                if (gd.getLoaiGiaoDich().equalsIgnoreCase("Nộp")) {
                    tongCongNo -= gd.getSoTien();
                } else if (gd.getLoaiGiaoDich().equalsIgnoreCase("Công nợ")) {
                    tongCongNo += gd.getSoTien();
                }
            }
        }
        return tongCongNo;
    }
    
    public List<SinhVien> lietKeSinhVienCongNo(String maHK) {
        List<SinhVien> svCongNo = new ArrayList<>();
        for (SinhVien sv : quanLySinhVien.getDanhSachSinhVien()) {
            double no = tinhCongNoHocPhi(sv.getMaSinhVien(), maHK);
            if (no > 0) {
                svCongNo.add(sv);
            }
        }
        return svCongNo;
    }
    
    public GiaoDichHocPhi timGiaoDichTheoMa(String maGD) {
        for (GiaoDichHocPhi gd : danhSachGiaoDich) {
            if (gd.getMaGiaoDich().equalsIgnoreCase(maGD)) {
                return gd;
            }
        }
        return null;
    }
}
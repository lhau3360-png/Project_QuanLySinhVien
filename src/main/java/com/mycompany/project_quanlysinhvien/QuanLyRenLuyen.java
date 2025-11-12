package com.mycompany.project_quanlysinhvien;

import java.util.ArrayList;
import java.util.List;

public class QuanLyRenLuyen {
    
    private List<DiemRenLuyen> danhSachDiemRL;
    private List<HoatDongNgoaiKhoa> danhSachHoatDong;

    private final String FILE_DIEM_RL = "diemrenluyen_data";
    private final String FILE_HOAT_DONG = "hoatdong_data";
    
    private XuLyDuLieu xuLyDuLieu;
    private DichVuTinhDiem dichVuTinhDiem;
    private QuanLySinhVien quanLySinhVien; 

    public QuanLyRenLuyen(XuLyDuLieu xuLyDuLieu, DichVuTinhDiem dichVuTinhDiem, QuanLySinhVien quanLySinhVien) {
        this.xuLyDuLieu = xuLyDuLieu;
        this.dichVuTinhDiem = dichVuTinhDiem;
        this.quanLySinhVien = quanLySinhVien;
        
        this.danhSachDiemRL = (List<DiemRenLuyen>) xuLyDuLieu.docDuLieu(FILE_DIEM_RL, DiemRenLuyen.class);
        if (this.danhSachDiemRL == null) this.danhSachDiemRL = new ArrayList<>();

        this.danhSachHoatDong = (List<HoatDongNgoaiKhoa>) xuLyDuLieu.docDuLieu(FILE_HOAT_DONG, HoatDongNgoaiKhoa.class);
        if (this.danhSachHoatDong == null) this.danhSachHoatDong = new ArrayList<>();
    }
    
    private void luuDuLieu() {
        xuLyDuLieu.luuDuLieu(danhSachDiemRL, FILE_DIEM_RL);
        xuLyDuLieu.luuDuLieu(danhSachHoatDong, FILE_HOAT_DONG);
    }

    // ---------------------- CRUD HOẠT ĐỘNG -----------------------
    
    public void themHoatDong(HoatDongNgoaiKhoa hoatDong) {
        if (quanLySinhVien.timKiemTheoMa(hoatDong.getMaSinhVien()) != null) {
            int diemCong = dichVuTinhDiem.tinhDiemCongHoatDong(hoatDong);
            hoatDong.setDiemCong(diemCong); 
            
            danhSachHoatDong.add(hoatDong);
            luuDuLieu();
        }
    }
    
    public boolean xoaHoatDong(String maHD) {
        for (int i = 0; i < danhSachHoatDong.size(); i++) {
            if (danhSachHoatDong.get(i).getMaHoatDong().equalsIgnoreCase(maHD)) {
                danhSachHoatDong.remove(i);
                luuDuLieu();
                return true;
            }
        }
        return false;
    }
    
    // ---------------------- CRUD ĐIỂM RÈN LUYỆN -----------------------
    
    public boolean themDiemRenLuyen(DiemRenLuyen diemRL) {
        // Kiểm tra xem điểm rèn luyện đã tồn tại chưa
        for (DiemRenLuyen drl : danhSachDiemRL) {
            if (drl.getMaSinhVien().equals(diemRL.getMaSinhVien()) && 
                drl.getMaHocKy().equals(diemRL.getMaHocKy())) {
                return false;
            }
        }
        
        danhSachDiemRL.add(diemRL);
        luuDuLieu();
        return true;
    }
    
    public boolean suaDiemRenLuyen(String maSV, String maHK, DiemRenLuyen diemRLMoi) {
        for (int i = 0; i < danhSachDiemRL.size(); i++) {
            DiemRenLuyen drl = danhSachDiemRL.get(i);
            if (drl.getMaSinhVien().equals(maSV) && drl.getMaHocKy().equals(maHK)) {
                diemRLMoi.setMaDiemRL(drl.getMaDiemRL());
                danhSachDiemRL.set(i, diemRLMoi);
                luuDuLieu();
                return true;
            }
        }
        return false;
    }
    
    public boolean xoaDiemRenLuyen(String maDRL) {
        for (int i = 0; i < danhSachDiemRL.size(); i++) {
            if (danhSachDiemRL.get(i).getMaDiemRL().equalsIgnoreCase(maDRL)) {
                danhSachDiemRL.remove(i);
                luuDuLieu();
                return true;
            }
        }
        return false;
    }
    
    public DiemRenLuyen timDiemRenLuyen(String maSV, String maHK) {
        for (DiemRenLuyen drl : danhSachDiemRL) {
            if (drl.getMaSinhVien().equalsIgnoreCase(maSV) && 
                drl.getMaHocKy().equalsIgnoreCase(maHK) &&
                drl.isLaKetQuaCuoiCung()) {
                return drl;
            }
        }
        return null;
    }
    
    public List<DiemRenLuyen> layTatCaDiemRenLuyen() {
        return danhSachDiemRL;
    }
    
    public int tinhTongDiemCongHoatDong(String maSV, String maHK) {
        int tongDiem = 0;
        for (HoatDongNgoaiKhoa hd : danhSachHoatDong) {
            if (hd.getMaHocKy().equals(maHK) && hd.getMaSinhVien().equalsIgnoreCase(maSV)) {
                tongDiem += hd.getDiemCong();
            }
        }
        return tongDiem;
    }
    
    // Getter methods
    public List<HoatDongNgoaiKhoa> getDanhSachHoatDong() {
        return danhSachHoatDong;
    }
    
    public List<DiemRenLuyen> getDanhSachDiemRL() {
        return danhSachDiemRL;
    }
    
    public int getSoLuongHoatDong() {
        return danhSachHoatDong.size();
    }
}
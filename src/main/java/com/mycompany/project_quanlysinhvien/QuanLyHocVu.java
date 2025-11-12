package com.mycompany.project_quanlysinhvien;

import java.util.ArrayList;
import java.util.List;

public class QuanLyHocVu {
    
    private List<KetQuaHocTap> danhSachKetQua;
    private final String TEN_FILE = "ketquahoctap_data";
    
    // Các lớp Service và Manager mà QuanLyHocVu phụ thuộc (Dependency Injection)
    private XuLyDuLieu xuLyDuLieu;
    private DichVuTinhDiem dichVuTinhDiem;
    private QuanLyHocPhan quanLyHocPhan;
    private QuanLySinhVien quanLySinhVien;

    public QuanLyHocVu(XuLyDuLieu xuLyDuLieu, DichVuTinhDiem dichVuTinhDiem, 
                      QuanLyHocPhan quanLyHocPhan, QuanLySinhVien quanLySinhVien) {
        this.xuLyDuLieu = xuLyDuLieu;
        this.dichVuTinhDiem = dichVuTinhDiem;
        this.quanLyHocPhan = quanLyHocPhan;
        this.quanLySinhVien = quanLySinhVien;
        
        this.danhSachKetQua = (List<KetQuaHocTap>) xuLyDuLieu.docDuLieu(TEN_FILE, KetQuaHocTap.class);
        if (this.danhSachKetQua == null) {
            this.danhSachKetQua = new ArrayList<>();
        }
    }
    
    private void luuDuLieu() {
        xuLyDuLieu.luuDuLieu(danhSachKetQua, TEN_FILE);
    }

    // ---------------------- CRUD ĐIỂM -----------------------
    
    public boolean nhapDiem(KetQuaHocTap ketQua) {
        // Kiểm tra xem điểm đã tồn tại chưa
        for (KetQuaHocTap kq : danhSachKetQua) {
            if (kq.getMaSinhVien().equals(ketQua.getMaSinhVien()) && 
                kq.getMaHocPhan().equals(ketQua.getMaHocPhan()) && 
                kq.getMaHocKy().equals(ketQua.getMaHocKy())) {
                return false; // Điểm đã tồn tại
            }
        }
        
        double diem10 = ketQua.tinhDiemTongKet();
        ketQua.setDiemHe4(dichVuTinhDiem.quyDoiThang4(diem10));
        ketQua.setKetQua(diem10 >= 4.0 ? "Đạt" : "Không đạt");
        
        danhSachKetQua.add(ketQua);
        luuDuLieu();
        
        capNhatGPATichLuy(ketQua.getMaSinhVien());
        return true;
    }
    
    public boolean suaDiem(String maSV, String maHP, String maHK, KetQuaHocTap ketQuaMoi) {
        for (int i = 0; i < danhSachKetQua.size(); i++) {
            KetQuaHocTap kq = danhSachKetQua.get(i);
            if (kq.getMaSinhVien().equals(maSV) && 
                kq.getMaHocPhan().equals(maHP) && 
                kq.getMaHocKy().equals(maHK)) {
                
                double diem10 = ketQuaMoi.tinhDiemTongKet();
                ketQuaMoi.setDiemHe4(dichVuTinhDiem.quyDoiThang4(diem10));
                ketQuaMoi.setKetQua(diem10 >= 4.0 ? "Đạt" : "Không đạt");
                
                danhSachKetQua.set(i, ketQuaMoi);
                luuDuLieu();
                
                capNhatGPATichLuy(maSV);
                return true;
            }
        }
        return false;
    }
    
    public boolean xoaDiem(String maSV, String maHP, String maHK) {
        for (int i = 0; i < danhSachKetQua.size(); i++) {
            KetQuaHocTap kq = danhSachKetQua.get(i);
            if (kq.getMaSinhVien().equals(maSV) && 
                kq.getMaHocPhan().equals(maHP) && 
                kq.getMaHocKy().equals(maHK)) {
                
                danhSachKetQua.remove(i);
                luuDuLieu();
                
                capNhatGPATichLuy(maSV);
                return true;
            }
        }
        return false;
    }
    
    public List<KetQuaHocTap> layBangDiemToanKhoa(String maSV) {
        List<KetQuaHocTap> bangDiem = new ArrayList<>();
        for (KetQuaHocTap kq : danhSachKetQua) {
            if (kq.getMaSinhVien().equalsIgnoreCase(maSV)) {
                bangDiem.add(kq);
            }
        }
        return bangDiem;
    }
    
    public List<KetQuaHocTap> layTatCaKetQua() {
        return danhSachKetQua;
    }
    
    public boolean capNhatGPATichLuy(String maSV) {
        List<KetQuaHocTap> bangDiem = layBangDiemToanKhoa(maSV);
        double gpaMoi = dichVuTinhDiem.tinhGPATichLuy(bangDiem, quanLyHocPhan);
        
        SinhVien sv = quanLySinhVien.timKiemTheoMa(maSV);
        if (sv != null) {
            sv.setDiemTBTL(gpaMoi);
            return quanLySinhVien.sua(maSV, sv); 
        }
        return false;
    }
}
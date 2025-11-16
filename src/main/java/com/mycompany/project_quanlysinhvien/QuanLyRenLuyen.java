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
    private QuanLyHocKy quanLyHocKy;

    public QuanLyRenLuyen(XuLyDuLieu xuLyDuLieu, DichVuTinhDiem dichVuTinhDiem, 
                         QuanLySinhVien quanLySinhVien, QuanLyHocKy quanLyHocKy) {
        this.xuLyDuLieu = xuLyDuLieu;
        this.dichVuTinhDiem = dichVuTinhDiem;
        this.quanLySinhVien = quanLySinhVien;
        this.quanLyHocKy = quanLyHocKy;
        
        this.danhSachDiemRL = (List<DiemRenLuyen>) xuLyDuLieu.docDuLieu(FILE_DIEM_RL, DiemRenLuyen.class);
        if (this.danhSachDiemRL == null) this.danhSachDiemRL = new ArrayList<>();

        this.danhSachHoatDong = (List<HoatDongNgoaiKhoa>) xuLyDuLieu.docDuLieu(FILE_HOAT_DONG, HoatDongNgoaiKhoa.class);
        if (this.danhSachHoatDong == null) this.danhSachHoatDong = new ArrayList<>();
    }
    
    private void luuDuLieu() {
        xuLyDuLieu.luuDuLieu(danhSachDiemRL, FILE_DIEM_RL);
        xuLyDuLieu.luuDuLieu(danhSachHoatDong, FILE_HOAT_DONG);
    }

    public boolean themHoatDong(HoatDongNgoaiKhoa hoatDong) {
        SinhVien sv = quanLySinhVien.timKiemTheoMa(hoatDong.getMaSinhVien());
        HocKy hk = quanLyHocKy.timKiemTheoMa(hoatDong.getMaHocKy());
        
        if (sv == null) {
            System.out.println("Loi: ma sinh vien khong ton tai");
            return false;
        }
        if (hk == null) {
            System.out.println("Loi: ma hoc ky khong ton tai");
            return false;
        }
        if (hk.daKetThuc()) {
            System.out.println("Loi: Khong the them hoat dong. Hoc ky " + hoatDong.getMaHocKy() + " da ket thuc.");
            return false;
        }
        
        int diemCong = dichVuTinhDiem.tinhDiemCongHoatDong(hoatDong);
        hoatDong.setDiemCong(diemCong);
        danhSachHoatDong.add(hoatDong);
        luuDuLieu();
        return true;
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

    public boolean capNhatDiemRenLuyen(String maSV, String maHK) {
        HocKy hk = quanLyHocKy.timKiemTheoMa(maHK);
        SinhVien sv = quanLySinhVien.timKiemTheoMa(maSV);
        
        if (sv == null) {
            System.out.println("Loi: Ma sinh vien khong ton tai.");
            return false;
        }
        if (hk == null) {
            System.out.println("Loi: Ma hoc ky khong ton tai.");
            return false;
        }
        if (!hk.daKetThuc()) {
            System.out.println("Loi: Khong the chot diem ren luyen. Hoc ky " + maHK + " chua ket thuc.");
            return false;
        }
        
        int diemCong = tinhTongDiemCongHoatDong(maSV, maHK);
        int tongDiem = Math.min(diemCong, 100);
        String xepLoai = dichVuTinhDiem.xepLoaiRenLuyen(tongDiem);
        
        String maDiemRLMoi = "DRL" + String.format("%03d", danhSachDiemRL.size() + 1);
        
        for (DiemRenLuyen drl : danhSachDiemRL) {
            if (drl.getMaSinhVien().equals(maSV) && drl.getMaHocKy().equals(maHK)) {
                System.out.println("Loi: Diem ren luyen da ton tai cho sinh vien nay trong ky nay.");
                return false;
            }
        }
        
        DiemRenLuyen drlMoi = new DiemRenLuyen(maDiemRLMoi, maSV, maHK, tongDiem, xepLoai, true);
        danhSachDiemRL.add(drlMoi);
        luuDuLieu();
        return true;
    }

    public DiemRenLuyen ketQuaRenLuyenTheoKy(String maSV, String maHK) {
        for (DiemRenLuyen drl : danhSachDiemRL) {
            if (drl.getMaSinhVien().equalsIgnoreCase(maSV) && 
                drl.getMaHocKy().equalsIgnoreCase(maHK) && 
                drl.isLaKetQuaCuoiCung()) {
                return drl;
            }
        }
        System.out.println("Canh bao: Khong tim thay ket qua Ren Luyen chinh thuc cho SV " + maSV + " trong ky " + maHK);
        return null;
    }
    
    public List<HoatDongNgoaiKhoa> layDanhSachHoatDongTheoSV(String maSV, String maHK) {
        List<HoatDongNgoaiKhoa> ketQua = new ArrayList<>();
        HocKy hk = quanLyHocKy.timKiemTheoMa(maHK);
        SinhVien sv = quanLySinhVien.timKiemTheoMa(maSV);
        
        if (sv == null) {
            System.out.println("Loi: ma sinh vien khong ton tai");
            return ketQua;
        }
        if (hk == null) {
            System.out.println("Loi: ma hoc ky khong ton tai");
            return ketQua;
        }
        
        for (HoatDongNgoaiKhoa hd : danhSachHoatDong) {
            if (hd.getMaSinhVien().equalsIgnoreCase(maSV) && 
                hd.getMaHocKy().equalsIgnoreCase(maHK)) {
                ketQua.add(hd);
            }
        }
        
        if (ketQua.isEmpty()) {
            System.out.println("Thong bao: Sinh vien " + maSV + " khong co hoat dong nao duoc ghi nhan trong ky " + maHK);
        }
        return ketQua;
    }
    public List<DiemRenLuyen> layDanhSachDiemRL() {
    return danhSachDiemRL;
}
}

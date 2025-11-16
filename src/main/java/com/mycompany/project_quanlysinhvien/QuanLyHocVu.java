package com.mycompany.project_quanlysinhvien;

import java.util.ArrayList;
import java.util.List;

public class QuanLyHocVu implements IQuanLy<KetQuaHocTap> {
    
    private List<KetQuaHocTap> danhSachKetQua;
    private final String TEN_FILE = "ketquahoctap_data";
    
    private XuLyDuLieu xuLyDuLieu;
    private DichVuTinhDiem dichVuTinhDiem;
    private QuanLyHocPhan quanLyHocPhan;
    private QuanLySinhVien quanLySinhVien;
    private QuanLyHocKy quanLyHocKy;

    public QuanLyHocVu(XuLyDuLieu xuLyDuLieu, DichVuTinhDiem dichVuTinhDiem, 
                      QuanLyHocPhan quanLyHocPhan, QuanLySinhVien quanLySinhVien,
                      QuanLyHocKy quanLyHocKy) {
        this.xuLyDuLieu = xuLyDuLieu;
        this.dichVuTinhDiem = dichVuTinhDiem;
        this.quanLyHocPhan = quanLyHocPhan;
        this.quanLySinhVien = quanLySinhVien;
        this.quanLyHocKy = quanLyHocKy;
        
        this.danhSachKetQua = (List<KetQuaHocTap>) xuLyDuLieu.docDuLieu(TEN_FILE, KetQuaHocTap.class);
        if (this.danhSachKetQua == null) {
            this.danhSachKetQua = new ArrayList<>();
        }
    }
    
    private void luuDuLieu() {
        xuLyDuLieu.luuDuLieu(danhSachKetQua, TEN_FILE);
    }

    @Override
    public boolean them(KetQuaHocTap kq) {
        HocKy hk = quanLyHocKy.timKiemTheoMa(kq.getMaHocKy());
        SinhVien sv = quanLySinhVien.timKiemTheoMa(kq.getMaSinhVien());
        HocPhan hp = quanLyHocPhan.timKiemTheoMa(kq.getMaHocPhan());
        
        if (hk == null) {
            System.out.println("Loi: Ma hoc ky khong ton tai.");
            return false;
        }
        if (sv == null) {
            System.out.println("Loi: Ma sinh vien khong ton tai.");
            return false;
        }
        if (hp == null) {
            System.out.println("Loi: Ma hoc phan khong ton tai.");
            return false;
        }
        if (hk.daKetThuc()) {
            System.out.println("Loi: Khong the them. Hoc ky " + kq.getMaHocKy() + " da ket thuc.");
            return false;
        }
        if (timKiemTheoMa(kq.getMaKetQua()) != null) {
            System.out.println("Loi: Ma ket qua da ton tai.");
            return false;
        }
         
        double diemHe10 = dichVuTinhDiem.tinhDiemTongKet(kq.getDiemThanhPhan(), kq.getDiemCuoiKy());
        kq.setDiemHe10(diemHe10);
        kq.setDiemHe4(dichVuTinhDiem.quyDoiThang4(diemHe10));
        
        // XÁC ĐỊNH KẾT QUẢ TỰ ĐỘNG DỰA TRÊN ĐIỂM
        String ketQua = dichVuTinhDiem.xacDinhKetQua(diemHe10, kq.getDiemHe4());
        kq.setKetQua(ketQua);
        
        danhSachKetQua.add(kq);
        luuDuLieu();
        return capNhatGPATichLuy(kq.getMaSinhVien());
    }
    
    @Override
    public boolean sua(String maKQ, KetQuaHocTap kqMoi) {
        HocKy hk = quanLyHocKy.timKiemTheoMa(kqMoi.getMaHocKy());
        SinhVien sv = quanLySinhVien.timKiemTheoMa(kqMoi.getMaSinhVien());
        HocPhan hp = quanLyHocPhan.timKiemTheoMa(kqMoi.getMaHocPhan());
        
        if (hk == null) {
            System.out.println("Loi: Ma hoc ky khong ton tai.");
            return false;
        }
        if (sv == null) {
            System.out.println("Loi: Ma sinh vien khong ton tai.");
            return false;
        }
        if (hp == null) {
            System.out.println("Loi: Ma hoc phan khong ton tai.");
            return false;
        }
        if (hk.daKetThuc()) {
            System.out.println("Loi: Khong the sua. Hoc ky " + kqMoi.getMaHocKy() + " da ket thuc.");
            return false;
        }
        
        for (int i = 0; i < danhSachKetQua.size(); i++) {
            if (danhSachKetQua.get(i).getMaKetQua() != null && danhSachKetQua.get(i).getMaKetQua().equalsIgnoreCase(maKQ)) {
                kqMoi.setMaKetQua(maKQ);
                
                double diemHe10 = dichVuTinhDiem.tinhDiemTongKet(kqMoi.getDiemThanhPhan(), kqMoi.getDiemCuoiKy());
                kqMoi.setDiemHe10(diemHe10);
                kqMoi.setDiemHe4(dichVuTinhDiem.quyDoiThang4(diemHe10));
                
                // XÁC ĐỊNH KẾT QUẢ TỰ ĐỘNG DỰA TRÊN ĐIỂM
                String ketQua = dichVuTinhDiem.xacDinhKetQua(diemHe10, kqMoi.getDiemHe4());
                kqMoi.setKetQua(ketQua);
                
                danhSachKetQua.set(i, kqMoi);
                luuDuLieu();
                return capNhatGPATichLuy(kqMoi.getMaSinhVien());
            }
        }
        System.out.println("Loi: Khong tim thay ma ket qua de sua.");
        return false;
    }
    
    @Override
    public boolean xoa(String maKQ) {
        KetQuaHocTap kq = timKiemTheoMa(maKQ);
        if (kq == null) {
            System.out.println("Loi: Khong tim thay ma ket qua de xoa.");
            return false;
        }
        
        HocKy hk = quanLyHocKy.timKiemTheoMa(kq.getMaHocKy());
        if (hk != null && hk.daKetThuc()) {
            System.out.println("Loi: Khong the xoa. Hoc ky " + kq.getMaHocKy() + " da ket thuc.");
            return false;
        }
        
        danhSachKetQua.remove(kq);
        luuDuLieu();
        return capNhatGPATichLuy(kq.getMaSinhVien());
    }

    @Override
    public KetQuaHocTap timKiemTheoMa(String maKQ) {
        for (KetQuaHocTap kq : danhSachKetQua) {
            // SỬA LỖI: THÊM KIỂM TRA NULL trước khi gọi equalsIgnoreCase
            if (kq.getMaKetQua() != null && kq.getMaKetQua().equalsIgnoreCase(maKQ)) {
                return kq;
            }
        }
        return null;
    }
    
    @Override
    public List<KetQuaHocTap> layDanhSach() {
        return danhSachKetQua;
    }

    public List<KetQuaHocTap> layBangDiemTheoHocKy(String maSV, String maHK) {
        List<KetQuaHocTap> bangDiemKy = new ArrayList<>();
        HocKy hk = quanLyHocKy.timKiemTheoMa(maHK);
        SinhVien sv = quanLySinhVien.timKiemTheoMa(maSV);
        
        if (hk == null) {
            System.out.println("Loi: ma hoc ky khong ton tai.");
            return bangDiemKy;
        }
        if (sv == null) {
            System.out.println("Loi: ma sinh vien khong ton tai.");
            return bangDiemKy;
        }
        
        for (KetQuaHocTap kq : danhSachKetQua) {
            if (kq.getMaSinhVien().equalsIgnoreCase(maSV) && kq.getMaHocKy().equalsIgnoreCase(maHK)) {
                bangDiemKy.add(kq);
            }
        }
        return bangDiemKy;
    }
    
    public void xemKetQuaHocKy(String maSV, String maHK) {
        HocKy hk = quanLyHocKy.timKiemTheoMa(maHK);
        SinhVien sv = quanLySinhVien.timKiemTheoMa(maSV);
        
        if (hk == null) {
            System.out.println("Loi: ma hoc ky khong ton tai.");
            return;
        }
        if (sv == null) {
            System.out.println("Loi: ma sinh vien khong ton tai.");
            return;
        }
        
        if (!hk.daKetThuc()) {
            System.out.println("Canh bao: hoc ky " + maHK + " chua ket thuc. Ket qua chi la TAM THOI.");
        }
        
        List<KetQuaHocTap> bangDiemKy = layBangDiemTheoHocKy(maSV, maHK);
        if (bangDiemKy.isEmpty()) {
            System.out.println("Khong tim thay ket qua hoc tap cho SV " + maSV + " trong ky " + maHK);
            return;
        }
        
        double gpaKy = dichVuTinhDiem.tinhGPA(bangDiemKy, quanLyHocPhan);
        String xepLoai = dichVuTinhDiem.xepLoaiHocLuc(gpaKy);
        
        System.out.println("--- KET QUA HOC KY " + maHK + " CUA SINH VIEN " + maSV + " ---");
        System.out.println("GPA Hoc ky: " + String.format("%.2f", gpaKy));
        System.out.println("Xep loai hoc luc: " + xepLoai);
    }
    
    public List<KetQuaHocTap> layBangDiemToanKhoa(String maSV) {
        List<KetQuaHocTap> bangDiem = new ArrayList<>();
        SinhVien sv = quanLySinhVien.timKiemTheoMa(maSV);
        
        if (sv == null) {
            System.out.println("Loi: ma sinh vien khong ton tai.");
            return bangDiem;
        }
        
        for (KetQuaHocTap kq : danhSachKetQua) {
            if (kq.getMaSinhVien().equalsIgnoreCase(maSV)) {
                bangDiem.add(kq);
            }
        }
        return bangDiem;
    }
   
    public boolean capNhatGPATichLuy(String maSV) {
        List<KetQuaHocTap> bangDiem = layBangDiemToanKhoa(maSV);
        double gpaMoi = dichVuTinhDiem.tinhGPA(bangDiem, quanLyHocPhan);
        SinhVien sv = quanLySinhVien.timKiemTheoMa(maSV);
        
        if (sv != null) {
            sv.setDiemTBTL(gpaMoi);
            return quanLySinhVien.sua(maSV, sv);
        }
        return false;
    }
}
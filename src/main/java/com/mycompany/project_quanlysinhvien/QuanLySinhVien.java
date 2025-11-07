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

public class QuanLySinhVien implements IQuanLy<SinhVien> {
    
    private List<SinhVien> danhSachSinhVien;
    private XuLyDuLieu xuLyDuLieu;
    private final String TEN_FILE = "sinhvien_data";
    
    public static int soLuongSinhVien = 0; // Thuộc tính static
    
    public QuanLySinhVien(XuLyDuLieu xuLyDuLieu) {
        this.xuLyDuLieu = xuLyDuLieu;
        this.danhSachSinhVien = (List<SinhVien>) xuLyDuLieu.docDuLieu(TEN_FILE, SinhVien.class);
        if (this.danhSachSinhVien == null) {
            this.danhSachSinhVien = new ArrayList<>();
        }
        soLuongSinhVien = this.danhSachSinhVien.size(); 
    }
    
    private void luuDuLieu() {
        xuLyDuLieu.luuDuLieu(danhSachSinhVien, TEN_FILE);
    }
    
    // ---------------------- TRIỂN KHAI CRUD TỪ INTERFACE -----------------------

    @Override
    public boolean them(SinhVien sv) {
        if (timKiemTheoMa(sv.getMaSinhVien()) != null) {
            System.out.println("Lỗi: Mã sinh viên đã tồn tại.");
            return false;
        }
        danhSachSinhVien.add(sv);
        soLuongSinhVien++; // Cập nhật thuộc tính static
        luuDuLieu();
        return true;
    }
    
    @Override
    public boolean sua(String maSV, SinhVien svMoi) {
        for (int i = 0; i < danhSachSinhVien.size(); i++) {
            if (danhSachSinhVien.get(i).getMaSinhVien().equalsIgnoreCase(maSV)) {
                svMoi.setMaSinhVien(maSV); // Đảm bảo mã SV không đổi khi sửa
                danhSachSinhVien.set(i, svMoi); 
                luuDuLieu();
                return true;
            }
        }
        System.out.println("Loi: Khong tim thay ma sinh vien de sua.");
        return false;
    }
    
    @Override
    public boolean xoa(String maSV) {
        SinhVien sv = timKiemTheoMa(maSV);
        if (sv != null) {
            danhSachSinhVien.remove(sv);
            soLuongSinhVien--; // Cập nhật thuộc tính static
            luuDuLieu();
            return true;
        }
        System.out.println("Loi: Khong tim thay ma sinh vien de xoa.");
        return false;
    }

    @Override
    public SinhVien timKiemTheoMa(String maSV) {
        for (SinhVien sv : danhSachSinhVien) {
            if (sv.getMaSinhVien().equalsIgnoreCase(maSV)) {
                return sv;
            }
        }
        return null;
    }
    
    @Override
    public List<SinhVien> layDanhSach() {
        return danhSachSinhVien;
    }

    // ---------------------- ĐA HÌNH & NGHIỆP VỤ RIÊNG -----------------------

    /**
     * Tìm kiếm sinh viên theo Tên (Đa hình - Overloading).
     */
    public List<SinhVien> timKiemTheoTen(String hoTen) {
        List<SinhVien> ketQua = new ArrayList<>();
        for (SinhVien sv : danhSachSinhVien) {
            // Tìm kiếm không phân biệt chữ hoa/thường
            if (sv.getHoTen().toLowerCase().contains(hoTen.toLowerCase())) {
                ketQua.add(sv);
            }
        }
        return ketQua;
    }
    
    public List<SinhVien> lietKeSinhVienCanhBao() {
        List<SinhVien> canhBao = new ArrayList<>();
        for(SinhVien sv : danhSachSinhVien) {
            if(sv.kiemTraCanhBaoHocTap()) { 
                canhBao.add(sv);
            }
        }
        return canhBao;
    }
    
    public static int layTongSoSinhVien() {
        return soLuongSinhVien;
    }

    public List<SinhVien> getDanhSachSinhVien() {
        return danhSachSinhVien;
    }
}

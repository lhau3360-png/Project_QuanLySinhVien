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

public class QuanLyHocPhan implements IQuanLy<HocPhan> {
    
    private List<HocPhan> danhSachHocPhan;
    private XuLyDuLieu xuLyDuLieu;
    private final String TEN_FILE = "hocphan_data"; 

    public QuanLyHocPhan(XuLyDuLieu xuLyDuLieu) {
        this.xuLyDuLieu = xuLyDuLieu;
        // Tải dữ liệu, ép kiểu (cast) sang List<HocPhan>
        this.danhSachHocPhan = (List<HocPhan>) xuLyDuLieu.docDuLieu(TEN_FILE, HocPhan.class);
        if (this.danhSachHocPhan == null) {
            this.danhSachHocPhan = new ArrayList<>();
        }
    }
    
    private void luuDuLieu() {
        xuLyDuLieu.luuDuLieu(danhSachHocPhan, TEN_FILE);
    }

    // ---------------------- TRIỂN KHAI CRUD TỪ INTERFACE -----------------------
    
    @Override
    public boolean them(HocPhan hp) {
        if (timKiemTheoMa(hp.getMaHocPhan()) != null) {
            System.out.println("Loi: ma hoc phan da ton tai.");
            return false;
        }
        danhSachHocPhan.add(hp);
        luuDuLieu();
        return true;
    }
    
    @Override
    public boolean sua(String maHP, HocPhan hpMoi) {
        for (int i = 0; i < danhSachHocPhan.size(); i++) {
            // Dùng mã cũ để tìm đối tượng
            if (danhSachHocPhan.get(i).getMaHocPhan().equalsIgnoreCase(maHP)) {
                // Đảm bảo không thay đổi mã gốc
                hpMoi.setMaHocPhan(maHP); 
                danhSachHocPhan.set(i, hpMoi); 
                luuDuLieu();
                return true;
            }
        }
        System.out.println("Lỗi: Không tìm thấy Mã học phần để sửa.");
        return false;
    }
    
    @Override
    public boolean xoa(String maHP) {
        HocPhan hp = timKiemTheoMa(maHP);
        if (hp != null) {
            danhSachHocPhan.remove(hp);
            luuDuLieu();
            return true;
        }
        System.out.println("Loi: Khong tim thay ma hoc phan de xoa.");
        return false;
    }

    @Override
    public HocPhan timKiemTheoMa(String maHP) {
        for (HocPhan hp : danhSachHocPhan) {
            if (hp.getMaHocPhan().equalsIgnoreCase(maHP)) {
                return hp;
            }
        }
        return null;
    }
    
    @Override
    public List<HocPhan> layDanhSach() {
        return danhSachHocPhan;
    }

    // ---------------------- NGHIỆP VỤ RIÊNG -----------------------
    
    public List<HocPhan> lietKeHocPhanBatBuoc() {
        List<HocPhan> ketQua = new ArrayList<>();
        for(HocPhan hp : danhSachHocPhan) {
            if(hp.isLaMonBatBuoc()) {
                ketQua.add(hp);
            }
        }
        return ketQua;
    }
}

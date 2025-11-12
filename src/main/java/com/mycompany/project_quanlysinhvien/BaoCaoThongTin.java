/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.project_quanlysinhvien;

/**
 *
 * @author LENOVO
 */
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class BaoCaoThongTin implements IBaoCao {
    
    private QuanLySinhVien quanLySinhVien;
    private QuanLyHocVu quanLyHocVu;
    private DichVuTinhDiem dichVuTinhDiem;
    private XuLyDuLieu xuLyDuLieu; 

    // Constructor
    public BaoCaoThongTin(QuanLySinhVien qlsv, QuanLyHocVu qlhv, DichVuTinhDiem dvtd, XuLyDuLieu xldl) {
        this.quanLySinhVien = qlsv;
        this.quanLyHocVu = qlhv;
        this.dichVuTinhDiem = dvtd;
        this.xuLyDuLieu = xldl;
    }

    @Override
    public String taoBaoCaoKetQuaHocTap(String maSV) {
        SinhVien sv = quanLySinhVien.timKiemTheoMa(maSV);
        if (sv == null) return "Khong tim thay sinh vien có ma: " + maSV;

        StringBuilder sb = new StringBuilder();
        sb.append("--- BANG DIEM TOAN KHOA ---\n");
        sb.append("Ho ten: ").append(sv.getHoTen()).append("\n");
        sb.append("GPA Tich luy: ").append(String.format("%.2f", sv.getDiemTBTL())).append("\n");
        sb.append("---------------------------\n");

        List<KetQuaHocTap> bangDiem = quanLyHocVu.layBangDiemToanKhoa(maSV);
        for (KetQuaHocTap kq : bangDiem) {
            sb.append(kq.getMaHocPhan()).append(" - Diem he 4: ").append(kq.getDiemHe4()).append("\n");
        }
        return sb.toString();
    }

    @Override
    public Map<String, Integer> thongKeXepLoaiHocLuc(String maHK) {
        Map<String, Integer> thongKe = new HashMap<>();
        thongKe.put("Xuat sac", 0);
        thongKe.put("Gioi", 0);
        thongKe.put("Kha", 0);
        thongKe.put("Trung binh", 0);

        // Lấy toàn bộ sinh viên và kiểm tra GPA của họ
        for (SinhVien sv : quanLySinhVien.layDanhSach()) {
            double gpa = sv.getDiemTBTL(); // Giả sử GPA đã được cập nhật
            String xepLoai = dichVuTinhDiem.xepLoaiHocLuc(gpa);
            
            // Cập nhật số lượng
            thongKe.put(xepLoai, thongKe.getOrDefault(xepLoai, 0) + 1);
        }
        return thongKe;
    }

    @Override
    public List<SinhVien> lietKeSinhVienCanhBao() {
        return quanLySinhVien.lietKeSinhVienCanhBao();
    }

    @Override
    public boolean xuatFileBaoCao(String noiDungBaoCao, String tenFile) {
        String duongDanFile = tenFile + ".txt";
        
        try (PrintWriter writer = new PrintWriter(new FileWriter(duongDanFile))) {          
            // Ghi toàn bộ chuỗi nội dung báo cáo vào file
            writer.print(noiDungBaoCao);         
            System.out.println("-> [SUCCESS] Đã xuất báo cáo thành công ra file: " + duongDanFile);
            return true;         
        } catch (IOException e) {
            System.err.println("-> [ERROR] Lỗi khi xuất báo cáo ra file " + duongDanFile + ": " + e.getMessage());
            return false;
        }
    }
}

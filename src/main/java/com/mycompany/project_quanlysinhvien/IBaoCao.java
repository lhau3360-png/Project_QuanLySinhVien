/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.project_quanlysinhvien;

/**
 *
 * @author LENOVO
 */
import java.util.List;
import java.util.Map;

/**
 * Interface định nghĩa các phương thức tạo báo cáo và thống kê.
 */
public interface IBaoCao {

    /** Tạo chuỗi báo cáo bảng điểm toàn khóa của một sinh viên. */
    public String taoBaoCaoKetQuaHocTap(String maSV);

    /** Thống kê số lượng sinh viên theo từng loại học lực trong một kỳ. */
    public Map<String, Integer> thongKeXepLoaiHocLuc(String maHK);

    /** Liệt kê danh sách sinh viên đang trong diện cảnh báo học vụ. */
    public List<SinhVien> lietKeSinhVienCanhBao();

    /** Xuất nội dung báo cáo ra file (ví dụ: .txt hoặc .csv). */
    public boolean xuatFileBaoCao(String noiDungBaoCao, String tenFile);
}

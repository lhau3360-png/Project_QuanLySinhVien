package com.mycompany.project_quanlysinhvien;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class MainGUI extends JFrame {
    private XuLyDuLieu xuLyDuLieu;
    private DichVuTinhDiem dichVuTinhDiem;
    private QuanLySinhVien quanLySinhVien;
    private QuanLyHocPhan quanLyHocPhan;
    private QuanLyHocBong quanLyHocBong;
    private QuanLyTaiChinh quanLyTaiChinh;
    private QuanLyHocVu quanLyHocVu;
    private QuanLyRenLuyen quanLyRenLuyen;
    private BaoCaoThongTin baoCaoThongTin;

    private JTabbedPane tabbedPane;
    private JTextArea consoleArea;

    public MainGUI() {
        initializeSystem();
        initializeGUI();
        loadInitialData();
    }

    private void initializeSystem() {
        try {
            System.out.println("Đang khởi tạo hệ thống...");
            
            xuLyDuLieu = new XuLyDuLieu();
            dichVuTinhDiem = new DichVuTinhDiem();
            
            quanLyHocPhan = new QuanLyHocPhan(xuLyDuLieu);
            quanLySinhVien = new QuanLySinhVien(xuLyDuLieu);
            
            quanLyHocBong = new QuanLyHocBong(xuLyDuLieu, quanLySinhVien);
            quanLyTaiChinh = new QuanLyTaiChinh(xuLyDuLieu, quanLySinhVien);
            quanLyHocVu = new QuanLyHocVu(xuLyDuLieu, dichVuTinhDiem, quanLyHocPhan, quanLySinhVien);
            quanLyRenLuyen = new QuanLyRenLuyen(xuLyDuLieu, dichVuTinhDiem, quanLySinhVien);
            baoCaoThongTin = new BaoCaoThongTin(quanLySinhVien, quanLyHocVu, dichVuTinhDiem, xuLyDuLieu);
            
            System.out.println("✓ Hệ thống khởi tạo thành công!");
            
        } catch (Exception e) {
            System.err.println("✗ Lỗi khởi tạo hệ thống: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void initializeGUI() {
        setTitle("HỆ THỐNG QUẢN LÝ SINH VIÊN - HOÀN CHỈNH");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);

        tabbedPane = new JTabbedPane();
        
        tabbedPane.addTab("📊 Tổng quan", createOverviewPanel());
        tabbedPane.addTab("👨‍🎓 Quản lý SV", createStudentManagementPanel());
        tabbedPane.addTab("📚 Học vụ", createAcademicPanel());
        tabbedPane.addTab("💰 Tài chính", createFinancialPanel());
        tabbedPane.addTab("🏆 Hoạt động", createActivityPanel());
        tabbedPane.addTab("📈 Báo cáo", createReportPanel());

        consoleArea = new JTextArea();
        consoleArea.setEditable(false);
        consoleArea.setBackground(Color.BLACK);
        consoleArea.setForeground(Color.GREEN);
        consoleArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        
        JScrollPane consoleScrollPane = new JScrollPane(consoleArea);
        consoleScrollPane.setPreferredSize(new Dimension(0, 150));

        setLayout(new BorderLayout());
        add(tabbedPane, BorderLayout.CENTER);
        add(consoleScrollPane, BorderLayout.SOUTH);

        redirectSystemOutput();
    }

    private void redirectSystemOutput() {
        PrintStream ps = new PrintStream(new TextAreaOutputStream(consoleArea));
        System.setOut(ps);
        System.setErr(ps);
    }

    // ==================== TAB TỔNG QUAN ====================
    private JPanel createOverviewPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        JLabel headerLabel = new JLabel("TỔNG QUAN HỆ THỐNG", JLabel.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 24));
        headerLabel.setForeground(new Color(0, 100, 200));
        panel.add(headerLabel, BorderLayout.NORTH);

        JPanel statsPanel = new JPanel(new GridLayout(2, 3, 10, 10));
        statsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        statsPanel.add(createStatCard("Tổng sinh viên", String.valueOf(QuanLySinhVien.layTongSoSinhVien()), Color.BLUE));
        statsPanel.add(createStatCard("Số học phần", String.valueOf(quanLyHocPhan.layDanhSach().size()), Color.GREEN));
        statsPanel.add(createStatCard("Học bổng", String.valueOf(quanLyHocBong.layDanhSach().size()), Color.ORANGE));
        statsPanel.add(createStatCard("Hoạt động", String.valueOf(quanLyRenLuyen.getSoLuongHoatDong()), Color.MAGENTA));
        statsPanel.add(createStatCard("Cảnh báo học tập", String.valueOf(quanLySinhVien.lietKeSinhVienCanhBao().size()), Color.RED));
        statsPanel.add(createStatCard("Giao dịch", String.valueOf(quanLyTaiChinh.layTatCaGiaoDich().size()), Color.CYAN));

        panel.add(statsPanel, BorderLayout.CENTER);

        JButton refreshBtn = new JButton("🔄 Làm mới dữ liệu");
        refreshBtn.addActionListener(e -> refreshStatistics());
        panel.add(refreshBtn, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createStatCard(String title, String value, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color, 2),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        card.setBackground(Color.WHITE);

        JLabel titleLabel = new JLabel(title, JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        
        JLabel valueLabel = new JLabel(value, JLabel.CENTER);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 24));
        valueLabel.setForeground(color);

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    // ==================== TAB QUẢN LÝ SINH VIÊN ====================
    private JPanel createStudentManagementPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Toolbar
        JPanel toolbar = new JPanel(new FlowLayout());
        JButton viewAllBtn = new JButton("👁️ Xem tất cả");
        JButton searchBtn = new JButton("🔍 Tìm kiếm");
        JButton addBtn = new JButton("➕ Thêm mới");
        JButton editBtn = new JButton("✏️ Sửa");
        JButton deleteBtn = new JButton("🗑️ Xóa");
        
        toolbar.add(viewAllBtn);
        toolbar.add(searchBtn);
        toolbar.add(addBtn);
        toolbar.add(editBtn);
        toolbar.add(deleteBtn);
        
        // Table
        String[] columnNames = {"Mã SV", "Họ tên", "Khóa", "GPA", "Tình trạng", "SĐT", "Email"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        
        panel.add(toolbar, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        // Event handlers
        viewAllBtn.addActionListener(e -> refreshStudentTable(tableModel));
        searchBtn.addActionListener(e -> searchStudent(table, tableModel));
        addBtn.addActionListener(e -> addNewStudent(tableModel));
        editBtn.addActionListener(e -> editStudent(table, tableModel));
        deleteBtn.addActionListener(e -> deleteStudent(table, tableModel));
        
        // Load data initially
        refreshStudentTable(tableModel);
        
        return panel;
    }

    private void refreshStudentTable(DefaultTableModel tableModel) {
        tableModel.setRowCount(0);
        for (SinhVien sv : quanLySinhVien.layDanhSach()) {
            tableModel.addRow(new Object[]{
                sv.getMaSinhVien(),
                sv.getHoTen(),
                sv.getKhoaHoc(),
                String.format("%.2f", sv.getDiemTBTL()),
                sv.getTinhTrang(),
                sv.getSoDienThoai(),
                sv.getEmail()
            });
        }
    }

    private void searchStudent(JTable table, DefaultTableModel tableModel) {
        String maSV = JOptionPane.showInputDialog(this, "Nhập mã sinh viên cần tìm:");
        if (maSV != null && !maSV.trim().isEmpty()) {
            boolean found = false;
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                if (tableModel.getValueAt(i, 0).toString().equalsIgnoreCase(maSV.trim())) {
                    // Tìm thấy - highlight dòng đó
                    table.setRowSelectionInterval(i, i);
                    table.scrollRectToVisible(table.getCellRect(i, 0, true));
                    table.setSelectionBackground(Color.YELLOW);
                    
                    // Hiển thị thông tin chi tiết
                    SinhVien sv = quanLySinhVien.timKiemTheoMa(maSV.trim());
                    if (sv != null) {
                        String info = "=== THÔNG TIN SINH VIÊN ===\n" +
                                     "Mã SV: " + sv.getMaSinhVien() + "\n" +
                                     "Họ tên: " + sv.getHoTen() + "\n" +
                                     "Khóa: " + sv.getKhoaHoc() + "\n" +
                                     "GPA: " + String.format("%.2f", sv.getDiemTBTL()) + "\n" +
                                     "Tình trạng: " + sv.getTinhTrang() + "\n" +
                                     "SĐT: " + sv.getSoDienThoai() + "\n" +
                                     "Email: " + sv.getEmail();
                        
                        JOptionPane.showMessageDialog(this, info, "Kết quả tìm kiếm", JOptionPane.INFORMATION_MESSAGE);
                    }
                    found = true;
                    break;
                }
            }
            
            if (!found) {
                JOptionPane.showMessageDialog(this, 
                    "Không tìm thấy sinh viên với mã: " + maSV, 
                    "Kết quả tìm kiếm", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }

    private void addNewStudent(DefaultTableModel tableModel) {
        JDialog dialog = new JDialog(this, "Thêm sinh viên mới", true);
        dialog.setLayout(new GridLayout(0, 2, 10, 10));
        dialog.setSize(400, 500);
        
        JTextField txtMaSV = new JTextField();
        JTextField txtHoTen = new JTextField();
        JTextField txtCCCD = new JTextField();
        JTextField txtNgaySinh = new JTextField("2003-01-01");
        JTextField txtDiaChi = new JTextField();
        JTextField txtSDT = new JTextField();
        JTextField txtEmail = new JTextField();
        JTextField txtKhoaHoc = new JTextField();
        JTextField txtNamNhapHoc = new JTextField("2023");
        JTextField txtDiemTB = new JTextField("0.0");
        JTextField txtTinChi = new JTextField("0");
        JComboBox<String> cbTinhTrang = new JComboBox<>(new String[]{"Đang học", "Bảo lưu", "Đã tốt nghiệp"});
        
        dialog.add(new JLabel("Mã SV*:"));
        dialog.add(txtMaSV);
        dialog.add(new JLabel("Họ tên*:"));
        dialog.add(txtHoTen);
        dialog.add(new JLabel("CCCD*:"));
        dialog.add(txtCCCD);
        dialog.add(new JLabel("Ngày sinh (YYYY-MM-DD):"));
        dialog.add(txtNgaySinh);
        dialog.add(new JLabel("Địa chỉ:"));
        dialog.add(txtDiaChi);
        dialog.add(new JLabel("SĐT:"));
        dialog.add(txtSDT);
        dialog.add(new JLabel("Email:"));
        dialog.add(txtEmail);
        dialog.add(new JLabel("Khóa học*:"));
        dialog.add(txtKhoaHoc);
        dialog.add(new JLabel("Năm nhập học:"));
        dialog.add(txtNamNhapHoc);
        dialog.add(new JLabel("Điểm TB:"));
        dialog.add(txtDiemTB);
        dialog.add(new JLabel("Tín chỉ:"));
        dialog.add(txtTinChi);
        dialog.add(new JLabel("Tình trạng:"));
        dialog.add(cbTinhTrang);
        
        JButton btnSave = new JButton("💾 Lưu");
        JButton btnCancel = new JButton("❌ Hủy");
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(btnSave);
        buttonPanel.add(btnCancel);
        
        dialog.add(new JLabel());
        dialog.add(buttonPanel);
        
        btnSave.addActionListener(e -> {
            try {
                SinhVien newSV = new SinhVien(
                    txtCCCD.getText(), txtHoTen.getText(), 
                    LocalDate.parse(txtNgaySinh.getText()), txtDiaChi.getText(),
                    txtSDT.getText(), txtEmail.getText(), txtMaSV.getText(),
                    txtKhoaHoc.getText(), Integer.parseInt(txtNamNhapHoc.getText()),
                    Double.parseDouble(txtDiemTB.getText()), 
                    Integer.parseInt(txtTinChi.getText()),
                    cbTinhTrang.getSelectedItem().toString()
                );
                
                if (quanLySinhVien.them(newSV)) {
                    JOptionPane.showMessageDialog(dialog, "Thêm sinh viên thành công!");
                    refreshStudentTable(tableModel);
                    dialog.dispose();
                } else {
                    JOptionPane.showMessageDialog(dialog, "Mã SV đã tồn tại!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Lỗi: " + ex.getMessage());
            }
        });
        
        btnCancel.addActionListener(e -> dialog.dispose());
        
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void editStudent(JTable table, DefaultTableModel tableModel) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn sinh viên cần sửa!");
            return;
        }
        
        String maSV = tableModel.getValueAt(selectedRow, 0).toString();
        SinhVien sv = quanLySinhVien.timKiemTheoMa(maSV);
        
        if (sv != null) {
            JDialog dialog = new JDialog(this, "Sửa thông tin sinh viên", true);
            dialog.setLayout(new GridLayout(0, 2, 10, 10));
            dialog.setSize(400, 500);
            
            JTextField txtHoTen = new JTextField(sv.getHoTen());
            JTextField txtCCCD = new JTextField(sv.getCCCD());
            JTextField txtNgaySinh = new JTextField(sv.getNgaySinh().toString());
            JTextField txtDiaChi = new JTextField(sv.getDiaChi());
            JTextField txtSDT = new JTextField(sv.getSoDienThoai());
            JTextField txtEmail = new JTextField(sv.getEmail());
            JTextField txtKhoaHoc = new JTextField(sv.getKhoaHoc());
            JTextField txtNamNhapHoc = new JTextField(String.valueOf(sv.getNamNhapHoc()));
            JTextField txtDiemTB = new JTextField(String.valueOf(sv.getDiemTBTL()));
            JTextField txtTinChi = new JTextField(String.valueOf(sv.getTongTinChiTichLuy()));
            JComboBox<String> cbTinhTrang = new JComboBox<>(new String[]{"Đang học", "Bảo lưu", "Đã tốt nghiệp"});
            cbTinhTrang.setSelectedItem(sv.getTinhTrang());
            
            dialog.add(new JLabel("Mã SV:"));
            dialog.add(new JLabel(maSV));
            dialog.add(new JLabel("Họ tên*:"));
            dialog.add(txtHoTen);
            dialog.add(new JLabel("CCCD*:"));
            dialog.add(txtCCCD);
            dialog.add(new JLabel("Ngày sinh (YYYY-MM-DD):"));
            dialog.add(txtNgaySinh);
            dialog.add(new JLabel("Địa chỉ:"));
            dialog.add(txtDiaChi);
            dialog.add(new JLabel("SĐT:"));
            dialog.add(txtSDT);
            dialog.add(new JLabel("Email:"));
            dialog.add(txtEmail);
            dialog.add(new JLabel("Khóa học*:"));
            dialog.add(txtKhoaHoc);
            dialog.add(new JLabel("Năm nhập học:"));
            dialog.add(txtNamNhapHoc);
            dialog.add(new JLabel("Điểm TB:"));
            dialog.add(txtDiemTB);
            dialog.add(new JLabel("Tín chỉ:"));
            dialog.add(txtTinChi);
            dialog.add(new JLabel("Tình trạng:"));
            dialog.add(cbTinhTrang);
            
            JButton btnSave = new JButton("💾 Cập nhật");
            JButton btnCancel = new JButton("❌ Hủy");
            
            JPanel buttonPanel = new JPanel();
            buttonPanel.add(btnSave);
            buttonPanel.add(btnCancel);
            
            dialog.add(new JLabel());
            dialog.add(buttonPanel);
            
            btnSave.addActionListener(e -> {
                try {
                    sv.setHoTen(txtHoTen.getText());
                    sv.setCCCD(txtCCCD.getText());
                    sv.setNgaySinh(LocalDate.parse(txtNgaySinh.getText()));
                    sv.setDiaChi(txtDiaChi.getText());
                    sv.setSoDienThoai(txtSDT.getText());
                    sv.setEmail(txtEmail.getText());
                    sv.setKhoaHoc(txtKhoaHoc.getText());
                    sv.setNamNhapHoc(Integer.parseInt(txtNamNhapHoc.getText()));
                    sv.setDiemTBTL(Double.parseDouble(txtDiemTB.getText()));
                    sv.setTongTinChiTichLuy(Integer.parseInt(txtTinChi.getText()));
                    sv.setTinhTrang(cbTinhTrang.getSelectedItem().toString());
                    
                    if (quanLySinhVien.sua(maSV, sv)) {
                        JOptionPane.showMessageDialog(dialog, "Cập nhật thành công!");
                        refreshStudentTable(tableModel);
                        dialog.dispose();
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(dialog, "Lỗi: " + ex.getMessage());
                }
            });
            
            btnCancel.addActionListener(e -> dialog.dispose());
            dialog.setLocationRelativeTo(this);
            dialog.setVisible(true);
        }
    }

    private void deleteStudent(JTable table, DefaultTableModel tableModel) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn sinh viên cần xóa!");
            return;
        }
        
        String maSV = tableModel.getValueAt(selectedRow, 0).toString();
        String tenSV = tableModel.getValueAt(selectedRow, 1).toString();
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Bạn có chắc muốn xóa sinh viên: " + tenSV + "?", "Xác nhận xóa", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (quanLySinhVien.xoa(maSV)) {
                JOptionPane.showMessageDialog(this, "Xóa sinh viên thành công!");
                refreshStudentTable(tableModel);
            } else {
                JOptionPane.showMessageDialog(this, "Xóa thất bại!");
            }
        }
    }

    // ==================== TAB HỌC VỤ ====================
    private JPanel createAcademicPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        JTabbedPane academicTabs = new JTabbedPane();
        academicTabs.addTab("📖 Học phần", createHocPhanPanel());
        academicTabs.addTab("📊 Kết quả học tập", createKetQuaHocTapPanel());
        academicTabs.addTab("🎓 Điểm rèn luyện", createDiemRenLuyenPanel());
        
        panel.add(academicTabs, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createHocPhanPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        JPanel toolbar = new JPanel(new FlowLayout());
        JButton addBtn = new JButton("➕ Thêm HP");
        JButton editBtn = new JButton("✏️ Sửa");
        JButton deleteBtn = new JButton("🗑️ Xóa");
        
        toolbar.add(addBtn);
        toolbar.add(editBtn);
        toolbar.add(deleteBtn);
        
        String[] columnNames = {"Mã HP", "Tên HP", "Số TC", "Khoa QL", "Bắt buộc"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        
        panel.add(toolbar, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        // Load data
        refreshHocPhanTable(tableModel);
        
        addBtn.addActionListener(e -> showAddHocPhanDialog(tableModel));
        editBtn.addActionListener(e -> showEditHocPhanDialog(table, tableModel));
        deleteBtn.addActionListener(e -> deleteHocPhan(table, tableModel));
        
        return panel;
    }

    private void refreshHocPhanTable(DefaultTableModel tableModel) {
        tableModel.setRowCount(0);
        for (HocPhan hp : quanLyHocPhan.layDanhSach()) {
            tableModel.addRow(new Object[]{
                hp.getMaHocPhan(),
                hp.getTenHocPhan(),
                hp.getSoTinChi(),
                hp.getKhoaQuanLy(),
                hp.isLaMonBatBuoc() ? "Có" : "Không"
            });
        }
    }

    private void showAddHocPhanDialog(DefaultTableModel tableModel) {
        JDialog dialog = new JDialog(this, "Thêm học phần mới", true);
        dialog.setLayout(new GridLayout(0, 2, 10, 10));
        dialog.setSize(400, 300);
        
        JTextField txtMaHP = new JTextField();
        JTextField txtTenHP = new JTextField();
        JTextField txtSoTC = new JTextField("3");
        JTextField txtKhoaQL = new JTextField();
        JCheckBox chkBatBuoc = new JCheckBox("", true);
        
        dialog.add(new JLabel("Mã HP*:"));
        dialog.add(txtMaHP);
        dialog.add(new JLabel("Tên HP*:"));
        dialog.add(txtTenHP);
        dialog.add(new JLabel("Số tín chỉ:"));
        dialog.add(txtSoTC);
        dialog.add(new JLabel("Khoa quản lý:"));
        dialog.add(txtKhoaQL);
        dialog.add(new JLabel("Môn bắt buộc:"));
        dialog.add(chkBatBuoc);
        
        JButton btnSave = new JButton("💾 Lưu");
        JButton btnCancel = new JButton("❌ Hủy");
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(btnSave);
        buttonPanel.add(btnCancel);
        
        dialog.add(new JLabel());
        dialog.add(buttonPanel);
        
        btnSave.addActionListener(e -> {
            try {
                HocPhan newHP = new HocPhan(
                    txtMaHP.getText(),
                    txtTenHP.getText(),
                    Integer.parseInt(txtSoTC.getText()),
                    txtKhoaQL.getText(),
                    chkBatBuoc.isSelected()
                );
                
                if (quanLyHocPhan.them(newHP)) {
                    JOptionPane.showMessageDialog(dialog, "Thêm học phần thành công!");
                    refreshHocPhanTable(tableModel);
                    dialog.dispose();
                } else {
                    JOptionPane.showMessageDialog(dialog, "Mã HP đã tồn tại!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Lỗi: " + ex.getMessage());
            }
        });
        
        btnCancel.addActionListener(e -> dialog.dispose());
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void showEditHocPhanDialog(JTable table, DefaultTableModel tableModel) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn học phần cần sửa!");
            return;
        }
        
        String maHP = tableModel.getValueAt(selectedRow, 0).toString();
        HocPhan hp = quanLyHocPhan.timKiemTheoMa(maHP);
        
        if (hp != null) {
            JDialog dialog = new JDialog(this, "Sửa học phần", true);
            dialog.setLayout(new GridLayout(0, 2, 10, 10));
            dialog.setSize(400, 300);
            
            JTextField txtTenHP = new JTextField(hp.getTenHocPhan());
            JTextField txtSoTC = new JTextField(String.valueOf(hp.getSoTinChi()));
            JTextField txtKhoaQL = new JTextField(hp.getKhoaQuanLy());
            JCheckBox chkBatBuoc = new JCheckBox("", hp.isLaMonBatBuoc());
            
            dialog.add(new JLabel("Mã HP:"));
            dialog.add(new JLabel(maHP));
            dialog.add(new JLabel("Tên HP*:"));
            dialog.add(txtTenHP);
            dialog.add(new JLabel("Số tín chỉ:"));
            dialog.add(txtSoTC);
            dialog.add(new JLabel("Khoa quản lý:"));
            dialog.add(txtKhoaQL);
            dialog.add(new JLabel("Môn bắt buộc:"));
            dialog.add(chkBatBuoc);
            
            JButton btnSave = new JButton("💾 Cập nhật");
            JButton btnCancel = new JButton("❌ Hủy");
            
            JPanel buttonPanel = new JPanel();
            buttonPanel.add(btnSave);
            buttonPanel.add(btnCancel);
            
            dialog.add(new JLabel());
            dialog.add(buttonPanel);
            
            btnSave.addActionListener(e -> {
                try {
                    HocPhan hpMoi = new HocPhan(
                        maHP,
                        txtTenHP.getText(),
                        Integer.parseInt(txtSoTC.getText()),
                        txtKhoaQL.getText(),
                        chkBatBuoc.isSelected()
                    );
                    
                    if (quanLyHocPhan.sua(maHP, hpMoi)) {
                        JOptionPane.showMessageDialog(dialog, "Cập nhật thành công!");
                        refreshHocPhanTable(tableModel);
                        dialog.dispose();
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(dialog, "Lỗi: " + ex.getMessage());
                }
            });
            
            btnCancel.addActionListener(e -> dialog.dispose());
            dialog.setLocationRelativeTo(this);
            dialog.setVisible(true);
        }
    }

    private void deleteHocPhan(JTable table, DefaultTableModel tableModel) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn học phần cần xóa!");
            return;
        }
        
        String maHP = tableModel.getValueAt(selectedRow, 0).toString();
        String tenHP = tableModel.getValueAt(selectedRow, 1).toString();
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Bạn có chắc muốn xóa học phần: " + tenHP + "?", "Xác nhận xóa", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (quanLyHocPhan.xoa(maHP)) {
                JOptionPane.showMessageDialog(this, "Xóa học phần thành công!");
                refreshHocPhanTable(tableModel);
            } else {
                JOptionPane.showMessageDialog(this, "Xóa thất bại!");
            }
        }
    }

    // ==================== KẾT QUẢ HỌC TẬP ====================
    private JPanel createKetQuaHocTapPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Panel tìm kiếm
        JPanel searchPanel = new JPanel(new FlowLayout());
        JTextField txtSearchMaSV = new JTextField(10);
        JButton btnSearch = new JButton("🔍 Tìm kiếm");
        JButton btnRefresh = new JButton("🔄 Tất cả");
        
        searchPanel.add(new JLabel("Mã SV:"));
        searchPanel.add(txtSearchMaSV);
        searchPanel.add(btnSearch);
        searchPanel.add(btnRefresh);
        
        // Panel thao tác
        JPanel actionPanel = new JPanel(new FlowLayout());
        JButton btnAdd = new JButton("➕ Thêm điểm");
        JButton btnEdit = new JButton("✏️ Sửa điểm");
        JButton btnDelete = new JButton("🗑️ Xóa điểm");
        
        actionPanel.add(btnAdd);
        actionPanel.add(btnEdit);
        actionPanel.add(btnDelete);
        
        // Bảng kết quả
        String[] columnNames = {"Mã SV", "Mã HP", "Mã HK", "Điểm TP", "Điểm CK", "Điểm 10", "Điểm 4", "Kết quả"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        
        // Layout
        JPanel northPanel = new JPanel(new BorderLayout());
        northPanel.add(searchPanel, BorderLayout.NORTH);
        northPanel.add(actionPanel, BorderLayout.SOUTH);
        
        panel.add(northPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        // Load dữ liệu ban đầu
        refreshKetQuaHocTapTable(tableModel, null);
        
        // Event handlers
        btnSearch.addActionListener(e -> {
            String maSV = txtSearchMaSV.getText().trim();
            if (!maSV.isEmpty()) {
                refreshKetQuaHocTapTable(tableModel, maSV);
                
                // KIỂM TRA VÀ THÔNG BÁO NẾU KHÔNG TÌM THẤY
                boolean found = false;
                for (int i = 0; i < tableModel.getRowCount(); i++) {
                    if (tableModel.getValueAt(i, 0).toString().equalsIgnoreCase(maSV)) {
                        found = true;
                        break;
                    }
                }
                
                if (!found && tableModel.getRowCount() > 0) {
                    JOptionPane.showMessageDialog(this, 
                        "Không tìm thấy kết quả học tập cho mã SV: " + maSV, 
                        "Kết quả tìm kiếm", 
                        JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });
        
        btnRefresh.addActionListener(e -> refreshKetQuaHocTapTable(tableModel, null));
        
        btnAdd.addActionListener(e -> showAddDiemDialog(tableModel));
        btnEdit.addActionListener(e -> showEditDiemDialog(table, tableModel));
        btnDelete.addActionListener(e -> deleteDiem(table, tableModel));
        
        return panel;
    }

    private void refreshKetQuaHocTapTable(DefaultTableModel tableModel, String maSV) {
        tableModel.setRowCount(0);
        List<KetQuaHocTap> danhSach;
        
        if (maSV != null && !maSV.isEmpty()) {
            danhSach = quanLyHocVu.layBangDiemToanKhoa(maSV);
        } else {
            danhSach = quanLyHocVu.layTatCaKetQua();
        }
        
        for (KetQuaHocTap kq : danhSach) {
            tableModel.addRow(new Object[]{
                kq.getMaSinhVien(),
                kq.getMaHocPhan(),
                kq.getMaHocKy(),
                String.format("%.1f", kq.getDiemThanhPhan()),
                String.format("%.1f", kq.getDiemCuoiKy()),
                String.format("%.2f", kq.getDiemHe10()),
                String.format("%.1f", kq.getDiemHe4()),
                kq.getKetQua()
            });
        }
    }

    private void showAddDiemDialog(DefaultTableModel tableModel) {
        JDialog dialog = new JDialog(this, "Thêm điểm mới", true);
        dialog.setLayout(new GridLayout(0, 2, 10, 10));
        dialog.setSize(400, 300);
        
        JTextField txtMaSV = new JTextField();
        JTextField txtMaHP = new JTextField();
        JTextField txtMaHK = new JTextField();
        JTextField txtDiemTP = new JTextField();
        JTextField txtDiemCK = new JTextField();
        
        dialog.add(new JLabel("Mã SV*:"));
        dialog.add(txtMaSV);
        dialog.add(new JLabel("Mã HP*:"));
        dialog.add(txtMaHP);
        dialog.add(new JLabel("Mã HK*:"));
        dialog.add(txtMaHK);
        dialog.add(new JLabel("Điểm TP:"));
        dialog.add(txtDiemTP);
        dialog.add(new JLabel("Điểm CK:"));
        dialog.add(txtDiemCK);
        
        JButton btnSave = new JButton("💾 Lưu");
        JButton btnCancel = new JButton("❌ Hủy");
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(btnSave);
        buttonPanel.add(btnCancel);
        
        dialog.add(new JLabel());
        dialog.add(buttonPanel);
        
        btnSave.addActionListener(e -> {
            try {
                // VALIDATION ĐIỂM SỐ
                double diemTP = Double.parseDouble(txtDiemTP.getText());
                double diemCK = Double.parseDouble(txtDiemCK.getText());
                
                if (diemTP < 0 || diemTP > 10 || diemCK < 0 || diemCK > 10) {
                    JOptionPane.showMessageDialog(dialog, "Điểm phải từ 0 đến 10!", "Lỗi nhập liệu", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                KetQuaHocTap kq = new KetQuaHocTap(
                    txtMaSV.getText(), 
                    txtMaHP.getText(), 
                    txtMaHK.getText(),
                    diemTP, 
                    diemCK,
                    0.0, 0.0, "Đạt"
                );
                
                if (quanLyHocVu.nhapDiem(kq)) {
                    JOptionPane.showMessageDialog(dialog, "Thêm điểm thành công!");
                    refreshKetQuaHocTapTable(tableModel, null);
                    dialog.dispose();
                } else {
                    JOptionPane.showMessageDialog(dialog, "Điểm đã tồn tại hoặc SV/HP không hợp lệ!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Điểm phải là số hợp lệ!", "Lỗi nhập liệu", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Lỗi: " + ex.getMessage());
            }
        });
        
        btnCancel.addActionListener(e -> dialog.dispose());
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void showEditDiemDialog(JTable table, DefaultTableModel tableModel) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn điểm cần sửa!");
            return;
        }
        
        String maSV = tableModel.getValueAt(selectedRow, 0).toString();
        String maHP = tableModel.getValueAt(selectedRow, 1).toString();
        String maHK = tableModel.getValueAt(selectedRow, 2).toString();
        
        // Tìm kết quả học tập hiện tại
        KetQuaHocTap kqHienTai = null;
        for (KetQuaHocTap kq : quanLyHocVu.layTatCaKetQua()) {
            if (kq.getMaSinhVien().equals(maSV) && kq.getMaHocPhan().equals(maHP) && kq.getMaHocKy().equals(maHK)) {
                kqHienTai = kq;
                break;
            }
        }
        
        if (kqHienTai != null) {
            JDialog dialog = new JDialog(this, "Sửa điểm", true);
            dialog.setLayout(new GridLayout(0, 2, 10, 10));
            dialog.setSize(400, 300);
            
            JTextField txtDiemTP = new JTextField(String.valueOf(kqHienTai.getDiemThanhPhan()));
            JTextField txtDiemCK = new JTextField(String.valueOf(kqHienTai.getDiemCuoiKy()));
            
            dialog.add(new JLabel("Mã SV:"));
            dialog.add(new JLabel(maSV));
            dialog.add(new JLabel("Mã HP:"));
            dialog.add(new JLabel(maHP));
            dialog.add(new JLabel("Mã HK:"));
            dialog.add(new JLabel(maHK));
            dialog.add(new JLabel("Điểm TP:"));
            dialog.add(txtDiemTP);
            dialog.add(new JLabel("Điểm CK:"));
            dialog.add(txtDiemCK);
            
            JButton btnSave = new JButton("💾 Cập nhật");
            JButton btnCancel = new JButton("❌ Hủy");
            
            JPanel buttonPanel = new JPanel();
            buttonPanel.add(btnSave);
            buttonPanel.add(btnCancel);
            
            dialog.add(new JLabel());
            dialog.add(buttonPanel);
            
            btnSave.addActionListener(e -> {
                try {
                    // VALIDATION ĐIỂM SỐ
                    double diemTP = Double.parseDouble(txtDiemTP.getText());
                    double diemCK = Double.parseDouble(txtDiemCK.getText());
                    
                    if (diemTP < 0 || diemTP > 10 || diemCK < 0 || diemCK > 10) {
                        JOptionPane.showMessageDialog(dialog, "Điểm phải từ 0 đến 10!", "Lỗi nhập liệu", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    KetQuaHocTap kqMoi = new KetQuaHocTap(
                        maSV, maHP, maHK,
                        diemTP, 
                        diemCK,
                        0.0, 0.0, "Đạt"
                    );
                    
                    if (quanLyHocVu.suaDiem(maSV, maHP, maHK, kqMoi)) {
                        JOptionPane.showMessageDialog(dialog, "Cập nhật điểm thành công!");
                        refreshKetQuaHocTapTable(tableModel, null);
                        dialog.dispose();
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "Điểm phải là số hợp lệ!", "Lỗi nhập liệu", JOptionPane.ERROR_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(dialog, "Lỗi: " + ex.getMessage());
                }
            });
            
            btnCancel.addActionListener(e -> dialog.dispose());
            dialog.setLocationRelativeTo(this);
            dialog.setVisible(true);
        }
    }

    private void deleteDiem(JTable table, DefaultTableModel tableModel) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn điểm cần xóa!");
            return;
        }
        
        String maSV = tableModel.getValueAt(selectedRow, 0).toString();
        String maHP = tableModel.getValueAt(selectedRow, 1).toString();
        String maHK = tableModel.getValueAt(selectedRow, 2).toString();
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Bạn có chắc muốn xóa điểm của " + maSV + " trong " + maHP + "?", 
            "Xác nhận xóa", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (quanLyHocVu.xoaDiem(maSV, maHP, maHK)) {
                JOptionPane.showMessageDialog(this, "Xóa điểm thành công!");
                refreshKetQuaHocTapTable(tableModel, null);
            } else {
                JOptionPane.showMessageDialog(this, "Xóa thất bại!");
            }
        }
    }

    // ==================== ĐIỂM RÈN LUYỆN ====================
    private JPanel createDiemRenLuyenPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        JPanel toolbar = new JPanel(new FlowLayout());
        JButton btnAdd = new JButton("➕ Thêm ĐRL");
        JButton btnSearch = new JButton("🔍 Tìm theo SV");
        JButton btnEdit = new JButton("✏️ Sửa");
        JButton btnDelete = new JButton("🗑️ Xóa");
        JButton btnRefresh = new JButton("🔄 Làm mới");
        
        toolbar.add(btnAdd);
        toolbar.add(btnSearch);
        toolbar.add(btnEdit);
        toolbar.add(btnDelete);
        toolbar.add(btnRefresh);
        
        String[] columnNames = {"Mã ĐRL", "Mã SV", "Mã HK", "Tổng điểm", "Xếp loại", "Chính thức"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        
        panel.add(toolbar, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        refreshDiemRenLuyenTable(tableModel);
        
        btnAdd.addActionListener(e -> showAddDiemRenLuyenDialog(tableModel));
        btnSearch.addActionListener(e -> {
            String maSV = JOptionPane.showInputDialog(this, "Nhập mã SV cần tìm điểm rèn luyện:");
            if (maSV != null && !maSV.trim().isEmpty()) {
                boolean found = false;
                for (int i = 0; i < tableModel.getRowCount(); i++) {
                    if (tableModel.getValueAt(i, 1).toString().equalsIgnoreCase(maSV.trim())) {
                        table.setRowSelectionInterval(i, i);
                        table.scrollRectToVisible(table.getCellRect(i, 0, true));
                        found = true;
                    }
                }
                
                if (!found) {
                    JOptionPane.showMessageDialog(this, 
                        "Không tìm thấy điểm rèn luyện cho mã SV: " + maSV, 
                        "Kết quả tìm kiếm", 
                        JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });
        btnEdit.addActionListener(e -> showEditDiemRenLuyenDialog(table, tableModel));
        btnDelete.addActionListener(e -> deleteDiemRenLuyen(table, tableModel));
        btnRefresh.addActionListener(e -> refreshDiemRenLuyenTable(tableModel));
        
        return panel;
    }

    private void refreshDiemRenLuyenTable(DefaultTableModel tableModel) {
        tableModel.setRowCount(0);
        for (DiemRenLuyen drl : quanLyRenLuyen.getDanhSachDiemRL()) {
            tableModel.addRow(new Object[]{
                drl.getMaDiemRL(),
                drl.getMaSinhVien(),
                drl.getMaHocKy(),
                drl.getTongDiem(),
                drl.getXepLoai(),
                drl.isLaKetQuaCuoiCung() ? "Có" : "Không"
            });
        }
    }

    private void showAddDiemRenLuyenDialog(DefaultTableModel tableModel) {
        JDialog dialog = new JDialog(this, "Thêm điểm rèn luyện", true);
        dialog.setLayout(new GridLayout(0, 2, 10, 10));
        dialog.setSize(400, 300);
        
        JTextField txtMaDRL = new JTextField();
        JTextField txtMaSV = new JTextField();
        JTextField txtMaHK = new JTextField();
        JTextField txtTongDiem = new JTextField();
        JComboBox<String> cbXepLoai = new JComboBox<>(new String[]{"Xuất sắc", "Tốt", "Khá", "Trung bình", "Yếu"});
        JCheckBox chkChinhThuc = new JCheckBox("", true);
        
        dialog.add(new JLabel("Mã ĐRL*:"));
        dialog.add(txtMaDRL);
        dialog.add(new JLabel("Mã SV*:"));
        dialog.add(txtMaSV);
        dialog.add(new JLabel("Mã HK*:"));
        dialog.add(txtMaHK);
        dialog.add(new JLabel("Tổng điểm:"));
        dialog.add(txtTongDiem);
        dialog.add(new JLabel("Xếp loại:"));
        dialog.add(cbXepLoai);
        dialog.add(new JLabel("Chính thức:"));
        dialog.add(chkChinhThuc);
        
        JButton btnSave = new JButton("💾 Lưu");
        JButton btnCancel = new JButton("❌ Hủy");
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(btnSave);
        buttonPanel.add(btnCancel);
        
        dialog.add(new JLabel());
        dialog.add(buttonPanel);
        
        btnSave.addActionListener(e -> {
            try {
                DiemRenLuyen newDRL = new DiemRenLuyen(
                    txtMaDRL.getText(),
                    txtMaSV.getText(),
                    txtMaHK.getText(),
                    Integer.parseInt(txtTongDiem.getText()),
                    cbXepLoai.getSelectedItem().toString(),
                    chkChinhThuc.isSelected()
                );
                
                if (quanLyRenLuyen.themDiemRenLuyen(newDRL)) {
                    JOptionPane.showMessageDialog(dialog, "Thêm điểm rèn luyện thành công!");
                    refreshDiemRenLuyenTable(tableModel);
                    dialog.dispose();
                } else {
                    JOptionPane.showMessageDialog(dialog, "Điểm rèn luyện đã tồn tại!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Lỗi: " + ex.getMessage());
            }
        });
        
        btnCancel.addActionListener(e -> dialog.dispose());
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void showEditDiemRenLuyenDialog(JTable table, DefaultTableModel tableModel) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn điểm rèn luyện cần sửa!");
            return;
        }
        
        String maDRL = tableModel.getValueAt(selectedRow, 0).toString();
        DiemRenLuyen drl = null;
        for (DiemRenLuyen d : quanLyRenLuyen.getDanhSachDiemRL()) {
            if (d.getMaDiemRL().equals(maDRL)) {
                drl = d;
                break;
            }
        }
        
        if (drl != null) {
            JDialog dialog = new JDialog(this, "Sửa điểm rèn luyện", true);
            dialog.setLayout(new GridLayout(0, 2, 10, 10));
            dialog.setSize(400, 300);
            
            JTextField txtTongDiem = new JTextField(String.valueOf(drl.getTongDiem()));
            JComboBox<String> cbXepLoai = new JComboBox<>(new String[]{"Xuất sắc", "Tốt", "Khá", "Trung bình", "Yếu"});
            cbXepLoai.setSelectedItem(drl.getXepLoai());
            JCheckBox chkChinhThuc = new JCheckBox("", drl.isLaKetQuaCuoiCung());
            
            dialog.add(new JLabel("Mã ĐRL:"));
            dialog.add(new JLabel(maDRL));
            dialog.add(new JLabel("Mã SV:"));
            dialog.add(new JLabel(drl.getMaSinhVien()));
            dialog.add(new JLabel("Mã HK:"));
            dialog.add(new JLabel(drl.getMaHocKy()));
            dialog.add(new JLabel("Tổng điểm:"));
            dialog.add(txtTongDiem);
            dialog.add(new JLabel("Xếp loại:"));
            dialog.add(cbXepLoai);
            dialog.add(new JLabel("Chính thức:"));
            dialog.add(chkChinhThuc);
            
            JButton btnSave = new JButton("💾 Cập nhật");
            JButton btnCancel = new JButton("❌ Hủy");
            
            JPanel buttonPanel = new JPanel();
            buttonPanel.add(btnSave);
            buttonPanel.add(btnCancel);
            
            dialog.add(new JLabel());
            dialog.add(buttonPanel);
            
            // SỬA LỖI EFFECTIVELY FINAL
            final DiemRenLuyen finalDrl = drl;
            final String finalMaDRL = maDRL;
            
            btnSave.addActionListener(e -> {
                try {
                    DiemRenLuyen drlMoi = new DiemRenLuyen(
                        finalMaDRL,
                        finalDrl.getMaSinhVien(),
                        finalDrl.getMaHocKy(),
                        Integer.parseInt(txtTongDiem.getText()),
                        cbXepLoai.getSelectedItem().toString(),
                        chkChinhThuc.isSelected()
                    );
                    
                    if (quanLyRenLuyen.suaDiemRenLuyen(finalDrl.getMaSinhVien(), finalDrl.getMaHocKy(), drlMoi)) {
                        JOptionPane.showMessageDialog(dialog, "Cập nhật thành công!");
                        refreshDiemRenLuyenTable(tableModel);
                        dialog.dispose();
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(dialog, "Lỗi: " + ex.getMessage());
                }
            });
            
            btnCancel.addActionListener(e -> dialog.dispose());
            dialog.setLocationRelativeTo(this);
            dialog.setVisible(true);
        }
    }

    private void deleteDiemRenLuyen(JTable table, DefaultTableModel tableModel) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn điểm rèn luyện cần xóa!");
            return;
        }
        
        String maDRL = tableModel.getValueAt(selectedRow, 0).toString();
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Bạn có chắc muốn xóa điểm rèn luyện này?", "Xác nhận xóa", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (quanLyRenLuyen.xoaDiemRenLuyen(maDRL)) {
                JOptionPane.showMessageDialog(this, "Xóa điểm rèn luyện thành công!");
                refreshDiemRenLuyenTable(tableModel);
            } else {
                JOptionPane.showMessageDialog(this, "Xóa thất bại!");
            }
        }
    }

    // ==================== TAB TÀI CHÍNH ====================
    private JPanel createFinancialPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        JTabbedPane financeTabs = new JTabbedPane();
        financeTabs.addTab("🏅 Học bổng", createHocBongPanel());
        financeTabs.addTab("💵 Học phí", createHocPhiPanel());
        
        panel.add(financeTabs, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createHocBongPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        JPanel toolbar = new JPanel(new FlowLayout());
        JButton addBtn = new JButton("➕ Thêm HB");
        JButton searchBtn = new JButton("🔍 Tìm theo SV");
        JButton editBtn = new JButton("✏️ Sửa");
        JButton deleteBtn = new JButton("🗑️ Xóa");
        
        toolbar.add(addBtn);
        toolbar.add(searchBtn);
        toolbar.add(editBtn);
        toolbar.add(deleteBtn);
        
        String[] columnNames = {"Mã HB", "Mã SV", "Mã HK", "Tên HB", "Giá trị", "Ngày cấp"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        
        panel.add(toolbar, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        refreshHocBongTable(tableModel);
        
        addBtn.addActionListener(e -> showAddHocBongDialog(tableModel));
        
        // THÊM CHỨC NĂNG TÌM KIẾM
        searchBtn.addActionListener(e -> {
            String maSV = JOptionPane.showInputDialog(this, "Nhập mã SV cần tìm học bổng:");
            if (maSV != null && !maSV.trim().isEmpty()) {
                boolean found = false;
                for (int i = 0; i < tableModel.getRowCount(); i++) {
                    if (tableModel.getValueAt(i, 1).toString().equalsIgnoreCase(maSV.trim())) {
                        table.setRowSelectionInterval(i, i);
                        table.scrollRectToVisible(table.getCellRect(i, 0, true));
                        found = true;
                    }
                }
                
                if (!found) {
                    JOptionPane.showMessageDialog(this, 
                        "Không tìm thấy học bổng cho mã SV: " + maSV, 
                        "Kết quả tìm kiếm", 
                        JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });
        
        return panel;
    }

    private void refreshHocBongTable(DefaultTableModel tableModel) {
        tableModel.setRowCount(0);
        for (HocBong hb : quanLyHocBong.layDanhSach()) {
            tableModel.addRow(new Object[]{
                hb.getMaHocBong(),
                hb.getMaSinhVien(),
                hb.getMaHocKy(),
                hb.getTenHocBong(),
                String.format("%,.0f VNĐ", hb.getGiaTri()),
                hb.getNgayCap().toString()
            });
        }
    }

    private void showAddHocBongDialog(DefaultTableModel tableModel) {
        JDialog dialog = new JDialog(this, "Thêm học bổng mới", true);
        dialog.setLayout(new GridLayout(0, 2, 10, 10));
        dialog.setSize(400, 300);
        
        JTextField txtMaHB = new JTextField();
        JTextField txtMaSV = new JTextField();
        JTextField txtMaHK = new JTextField();
        JTextField txtTenHB = new JTextField();
        JTextField txtGiaTri = new JTextField();
        JTextField txtNgayCap = new JTextField(LocalDate.now().toString());
        
        dialog.add(new JLabel("Mã HB*:"));
        dialog.add(txtMaHB);
        dialog.add(new JLabel("Mã SV*:"));
        dialog.add(txtMaSV);
        dialog.add(new JLabel("Mã HK:"));
        dialog.add(txtMaHK);
        dialog.add(new JLabel("Tên HB:"));
        dialog.add(txtTenHB);
        dialog.add(new JLabel("Giá trị:"));
        dialog.add(txtGiaTri);
        dialog.add(new JLabel("Ngày cấp:"));
        dialog.add(txtNgayCap);
        
        JButton btnSave = new JButton("💾 Lưu");
        JButton btnCancel = new JButton("❌ Hủy");
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(btnSave);
        buttonPanel.add(btnCancel);
        
        dialog.add(new JLabel());
        dialog.add(buttonPanel);
        
        btnSave.addActionListener(e -> {
            try {
                HocBong newHB = new HocBong(
                    txtMaHB.getText(),
                    txtMaSV.getText(),
                    txtMaHK.getText(),
                    txtTenHB.getText(),
                    Double.parseDouble(txtGiaTri.getText()),
                    LocalDate.parse(txtNgayCap.getText())
                );
                
                if (quanLyHocBong.them(newHB)) {
                    JOptionPane.showMessageDialog(dialog, "Thêm học bổng thành công!");
                    refreshHocBongTable(tableModel);
                    dialog.dispose();
                } else {
                    JOptionPane.showMessageDialog(dialog, "Mã HB đã tồn tại hoặc SV không tồn tại!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Lỗi: " + ex.getMessage());
            }
        });
        
        btnCancel.addActionListener(e -> dialog.dispose());
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    // ==================== HỌC PHÍ ====================
    private JPanel createHocPhiPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        JPanel toolbar = new JPanel(new FlowLayout());
        JButton btnAdd = new JButton("➕ Thêm GD");
        JButton btnSearch = new JButton("🔍 Tìm theo SV");
        JButton btnEdit = new JButton("✏️ Sửa");
        JButton btnDelete = new JButton("🗑️ Xóa");
        JButton btnCongNo = new JButton("📋 SV công nợ");
        
        toolbar.add(btnAdd);
        toolbar.add(btnSearch);
        toolbar.add(btnEdit);
        toolbar.add(btnDelete);
        toolbar.add(btnCongNo);
        
        String[] columnNames = {"Mã GD", "Mã SV", "Mã HK", "Số tiền", "Loại GD", "Thời gian"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        
        panel.add(toolbar, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        refreshHocPhiTable(tableModel);
        
        btnAdd.addActionListener(e -> showAddGiaoDichDialog(tableModel));
        btnSearch.addActionListener(e -> {
            String maSV = JOptionPane.showInputDialog(this, "Nhập mã SV cần tìm giao dịch:");
            if (maSV != null && !maSV.trim().isEmpty()) {
                boolean found = false;
                for (int i = 0; i < tableModel.getRowCount(); i++) {
                    if (tableModel.getValueAt(i, 1).toString().equalsIgnoreCase(maSV.trim())) {
                        table.setRowSelectionInterval(i, i);
                        table.scrollRectToVisible(table.getCellRect(i, 0, true));
                        found = true;
                    }
                }
                
                if (!found) {
                    JOptionPane.showMessageDialog(this, 
                        "Không tìm thấy giao dịch cho mã SV: " + maSV, 
                        "Kết quả tìm kiếm", 
                        JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });
        btnCongNo.addActionListener(e -> showSinhVienCongNo());
        
        return panel;
    }

    private void refreshHocPhiTable(DefaultTableModel tableModel) {
        tableModel.setRowCount(0);
        for (GiaoDichHocPhi gd : quanLyTaiChinh.layTatCaGiaoDich()) {
            tableModel.addRow(new Object[]{
                gd.getMaGiaoDich(),
                gd.getMaSinhVien(),
                gd.getMaHocKy(),
                String.format("%,.0f VNĐ", gd.getSoTien()),
                gd.getLoaiGiaoDich(),
                gd.getThoiGianGiaoDich().toString()
            });
        }
    }

    private void showAddGiaoDichDialog(DefaultTableModel tableModel) {
        JDialog dialog = new JDialog(this, "Thêm giao dịch học phí", true);
        dialog.setLayout(new GridLayout(0, 2, 10, 10));
        dialog.setSize(400, 300);
        
        JTextField txtMaGD = new JTextField();
        JTextField txtMaSV = new JTextField();
        JTextField txtMaHK = new JTextField();
        JTextField txtSoTien = new JTextField();
        JComboBox<String> cbLoaiGD = new JComboBox<>(new String[]{"Công nợ", "Nộp"});
        JTextField txtThoiGian = new JTextField(LocalDateTime.now().toString());
        
        dialog.add(new JLabel("Mã GD*:"));
        dialog.add(txtMaGD);
        dialog.add(new JLabel("Mã SV*:"));
        dialog.add(txtMaSV);
        dialog.add(new JLabel("Mã HK:"));
        dialog.add(txtMaHK);
        dialog.add(new JLabel("Số tiền:"));
        dialog.add(txtSoTien);
        dialog.add(new JLabel("Loại GD:"));
        dialog.add(cbLoaiGD);
        dialog.add(new JLabel("Thời gian:"));
        dialog.add(txtThoiGian);
        
        JButton btnSave = new JButton("💾 Lưu");
        JButton btnCancel = new JButton("❌ Hủy");
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(btnSave);
        buttonPanel.add(btnCancel);
        
        dialog.add(new JLabel());
        dialog.add(buttonPanel);
        
        btnSave.addActionListener(e -> {
            try {
                GiaoDichHocPhi newGD = new GiaoDichHocPhi(
                    txtMaGD.getText(),
                    txtMaSV.getText(),
                    txtMaHK.getText(),
                    Double.parseDouble(txtSoTien.getText()),
                    cbLoaiGD.getSelectedItem().toString(),
                    LocalDateTime.parse(txtThoiGian.getText())
                );
                
                if (quanLyTaiChinh.themGiaoDich(newGD)) {
                    JOptionPane.showMessageDialog(dialog, "Thêm giao dịch thành công!");
                    refreshHocPhiTable(tableModel);
                    dialog.dispose();
                } else {
                    JOptionPane.showMessageDialog(dialog, "Mã GD đã tồn tại hoặc SV không tồn tại!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Lỗi: " + ex.getMessage());
            }
        });
        
        btnCancel.addActionListener(e -> dialog.dispose());
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void showSinhVienCongNo() {
        String maHK = JOptionPane.showInputDialog(this, "Nhập mã học kỳ (ví dụ: HK12023):");
        if (maHK != null && !maHK.trim().isEmpty()) {
            var dsCongNo = quanLyTaiChinh.lietKeSinhVienCongNo(maHK.trim());
            StringBuilder sb = new StringBuilder();
            sb.append("=== DANH SÁCH SINH VIÊN CÔNG NỢ HỌC KỲ ").append(maHK).append(" ===\n\n");
            
            if (dsCongNo.isEmpty()) {
                sb.append("Không có sinh viên nào có công nợ trong học kỳ này.");
            } else {
                for (SinhVien sv : dsCongNo) {
                    double congNo = quanLyTaiChinh.tinhCongNoHocPhi(sv.getMaSinhVien(), maHK);
                    sb.append(String.format("Mã: %s | Tên: %s | Công nợ: %,.0f VNĐ\n", 
                        sv.getMaSinhVien(), sv.getHoTen(), congNo));
                }
            }
            
            JTextArea textArea = new JTextArea(sb.toString());
            textArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setPreferredSize(new Dimension(600, 400));
            
            JOptionPane.showMessageDialog(this, scrollPane, "Sinh viên công nợ", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // ==================== TAB HOẠT ĐỘNG ====================
    private JPanel createActivityPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        JPanel toolbar = new JPanel(new FlowLayout());
        JButton addBtn = new JButton("➕ Thêm HĐ");
        JButton searchBtn = new JButton("🔍 Tìm theo SV");
        JButton viewBtn = new JButton("👁️ Xem tất cả");
        JButton deleteBtn = new JButton("🗑️ Xóa HĐ");
        
        toolbar.add(addBtn);
        toolbar.add(searchBtn);
        toolbar.add(viewBtn);
        toolbar.add(deleteBtn);
        
        String[] columnNames = {"Mã HĐ", "Mã SV", "Mã HK", "Tên CLB", "Vị trí", "Thời gian", "Điểm cộng"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        
        panel.add(toolbar, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        refreshHoatDongTable(tableModel);
        
        addBtn.addActionListener(e -> showAddHoatDongDialog(tableModel));
        searchBtn.addActionListener(e -> {
            String maSV = JOptionPane.showInputDialog(this, "Nhập mã SV cần tìm hoạt động:");
            if (maSV != null && !maSV.trim().isEmpty()) {
                boolean found = false;
                for (int i = 0; i < tableModel.getRowCount(); i++) {
                    if (tableModel.getValueAt(i, 1).toString().equalsIgnoreCase(maSV.trim())) {
                        table.setRowSelectionInterval(i, i);
                        table.scrollRectToVisible(table.getCellRect(i, 0, true));
                        found = true;
                    }
                }
                
                if (!found) {
                    JOptionPane.showMessageDialog(this, 
                        "Không tìm thấy hoạt động cho mã SV: " + maSV, 
                        "Kết quả tìm kiếm", 
                        JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });
        viewBtn.addActionListener(e -> refreshHoatDongTable(tableModel));
        deleteBtn.addActionListener(e -> deleteHoatDong(table, tableModel));
        
        return panel;
    }

    private void refreshHoatDongTable(DefaultTableModel tableModel) {
        tableModel.setRowCount(0);
        for (HoatDongNgoaiKhoa hd : quanLyRenLuyen.getDanhSachHoatDong()) {
            tableModel.addRow(new Object[]{
                hd.getMaHoatDong(),
                hd.getMaSinhVien(),
                hd.getMaHocKy(),
                hd.getTenCLB(),
                hd.getViTri(),
                hd.getThoiGianThamGia() + " tháng",
                hd.getDiemCong()
            });
        }
    }

    private void showAddHoatDongDialog(DefaultTableModel tableModel) {
        JDialog dialog = new JDialog(this, "Thêm hoạt động mới", true);
        dialog.setLayout(new GridLayout(0, 2, 10, 10));
        dialog.setSize(400, 300);
        
        JTextField txtMaHD = new JTextField();
        JTextField txtMaSV = new JTextField();
        JTextField txtMaHK = new JTextField();
        JTextField txtTenCLB = new JTextField();
        JTextField txtViTri = new JTextField();
        JTextField txtThoiGian = new JTextField("3");
        
        dialog.add(new JLabel("Mã HĐ*:"));
        dialog.add(txtMaHD);
        dialog.add(new JLabel("Mã SV*:"));
        dialog.add(txtMaSV);
        dialog.add(new JLabel("Mã HK:"));
        dialog.add(txtMaHK);
        dialog.add(new JLabel("Tên CLB:"));
        dialog.add(txtTenCLB);
        dialog.add(new JLabel("Vị trí:"));
        dialog.add(txtViTri);
        dialog.add(new JLabel("Thời gian (tháng):"));
        dialog.add(txtThoiGian);
        
        JButton btnSave = new JButton("💾 Lưu");
        JButton btnCancel = new JButton("❌ Hủy");
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(btnSave);
        buttonPanel.add(btnCancel);
        
        dialog.add(new JLabel());
        dialog.add(buttonPanel);
        
        btnSave.addActionListener(e -> {
            try {
                HoatDongNgoaiKhoa newHD = new HoatDongNgoaiKhoa(
                    txtMaHD.getText(),
                    txtMaSV.getText(),
                    txtMaHK.getText(),
                    txtTenCLB.getText(),
                    txtViTri.getText(),
                    Integer.parseInt(txtThoiGian.getText())
                );
                
                quanLyRenLuyen.themHoatDong(newHD);
                JOptionPane.showMessageDialog(dialog, "Thêm hoạt động thành công!");
                refreshHoatDongTable(tableModel);
                dialog.dispose();
                
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Lỗi: " + ex.getMessage());
            }
        });
        
        btnCancel.addActionListener(e -> dialog.dispose());
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void deleteHoatDong(JTable table, DefaultTableModel tableModel) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn hoạt động cần xóa!");
            return;
        }
        
        String maHD = tableModel.getValueAt(selectedRow, 0).toString();
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Bạn có chắc muốn xóa hoạt động này?", "Xác nhận xóa", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (quanLyRenLuyen.xoaHoatDong(maHD)) {
                JOptionPane.showMessageDialog(this, "Xóa hoạt động thành công!");
                refreshHoatDongTable(tableModel);
            } else {
                JOptionPane.showMessageDialog(this, "Xóa thất bại!");
            }
        }
    }

    // ==================== TAB BÁO CÁO ====================
    private JPanel createReportPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JButton btnBaoCaoSV = new JButton("📋 Báo cáo SV");
        JButton btnThongKeHocLuc = new JButton("📊 Thống kê học lực");
        JButton btnSinhVienCanhBao = new JButton("⚠️ SV cảnh báo");
        JButton btnXuatBaoCao = new JButton("💾 Xuất báo cáo");
        
        buttonPanel.add(btnBaoCaoSV);
        buttonPanel.add(btnThongKeHocLuc);
        buttonPanel.add(btnSinhVienCanhBao);
        buttonPanel.add(btnXuatBaoCao);
        
        JTextArea reportArea = new JTextArea();
        reportArea.setEditable(false);
        reportArea.setFont(new Font("Arial", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(reportArea);
        
        panel.add(buttonPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        btnBaoCaoSV.addActionListener(e -> {
            String maSV = JOptionPane.showInputDialog(this, "Nhập mã sinh viên:");
            if (maSV != null && !maSV.trim().isEmpty()) {
                String report = baoCaoThongTin.taoBaoCaoKetQuaHocTap(maSV.trim());
                if (report.contains("Không tìm thấy")) {
                    JOptionPane.showMessageDialog(this, report, "Kết quả tìm kiếm", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    reportArea.setText(report);
                }
            }
        });
        
        btnThongKeHocLuc.addActionListener(e -> {
            String maHK = JOptionPane.showInputDialog(this, "Nhập mã học kỳ (ví dụ: HK12023):");
            if (maHK != null) {
                var thongKe = baoCaoThongTin.thongKeXepLoaiHocLuc(maHK);
                StringBuilder sb = new StringBuilder();
                sb.append("=== THỐNG KÊ XẾP LOẠI HỌC LỰC ===\n\n");
                for (var entry : thongKe.entrySet()) {
                    sb.append(String.format("%-15s: %d sinh viên\n", entry.getKey(), entry.getValue()));
                }
                reportArea.setText(sb.toString());
            }
        });
        
        btnSinhVienCanhBao.addActionListener(e -> {
            var dsCanhBao = baoCaoThongTin.lietKeSinhVienCanhBao();
            StringBuilder sb = new StringBuilder();
            sb.append("=== DANH SÁCH SINH VIÊN CẢNH BÁO HỌC TẬP ===\n\n");
            if (dsCanhBao.isEmpty()) {
                sb.append("Không có sinh viên nào bị cảnh báo học tập.");
            } else {
                for (SinhVien sv : dsCanhBao) {
                    sb.append(String.format("Mã: %s | Tên: %s | GPA: %.2f\n", 
                        sv.getMaSinhVien(), sv.getHoTen(), sv.getDiemTBTL()));
                }
            }
            reportArea.setText(sb.toString());
        });
        
        btnXuatBaoCao.addActionListener(e -> {
            String tenFile = JOptionPane.showInputDialog(this, "Nhập tên file (không .txt):");
            if (tenFile != null && !tenFile.trim().isEmpty()) {
                boolean result = baoCaoThongTin.xuatFileBaoCao(reportArea.getText(), tenFile.trim());
                if (result) {
                    JOptionPane.showMessageDialog(this, "Xuất báo cáo thành công!");
                }
            }
        });
        
        return panel;
    }

    // ==================== CÁC PHƯƠNG THỨC HỖ TRỢ ====================
    private void loadInitialData() {
        System.out.println("Đang tải dữ liệu ban đầu...");
        displayAllStudents();
    }

    private void refreshStatistics() {
        System.out.println("Đang làm mới thống kê...");
        JOptionPane.showMessageDialog(this, "Đã làm mới dữ liệu!");
    }

    private void displayAllStudents() {
        System.out.println("=== DANH SÁCH SINH VIÊN ===");
        for (SinhVien sv : quanLySinhVien.layDanhSach()) {
            System.out.printf("Mã SV: %s | Tên: %s | GPA: %.2f | Trạng thái: %s%n",
                sv.getMaSinhVien(), sv.getHoTen(), sv.getDiemTBTL(), sv.getTinhTrang());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainGUI gui = new MainGUI();
            gui.setVisible(true);
            System.out.println("=== HỆ THỐNG QUẢN LÝ SINH VIÊN HOÀN CHỈNH ===");
            System.out.println("Phiên bản: 2.0 - Đầy đủ tính năng CRUD");
            System.out.println("Tổng số sinh viên: " + QuanLySinhVien.layTongSoSinhVien());
            System.out.println("=============================================");
        });
    }
}
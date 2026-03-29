package gui;

import dao.NhanVienDAO;
import model.NhanVien;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Giao diện quản lý nhân viên
 */
public class NhanVienFrame extends JFrame {
    private NhanVienDAO nhanVienDAO;
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField txtMa, txtTen, txtSDT, txtChucVu, txtTimKiem;

    public NhanVienFrame(NhanVienDAO nhanVienDAO) {
        this.nhanVienDAO = nhanVienDAO;
        setTitle("Quản lý Nhân viên");
        setSize(800, 500);
        setLocationRelativeTo(null);
        initUI();
        loadDanhSach();
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel nhập liệu
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Thông tin nhân viên"));

        inputPanel.add(new JLabel("Mã nhân viên:"));
        txtMa = new JTextField();
        inputPanel.add(txtMa);

        inputPanel.add(new JLabel("Tên nhân viên:"));
        txtTen = new JTextField();
        inputPanel.add(txtTen);

        inputPanel.add(new JLabel("Số điện thoại:"));
        txtSDT = new JTextField();
        inputPanel.add(txtSDT);

        inputPanel.add(new JLabel("Chức vụ:"));
        txtChucVu = new JTextField();
        inputPanel.add(txtChucVu);

        mainPanel.add(inputPanel, BorderLayout.NORTH);

        // Panel buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));

        JButton btnThem = new JButton("Thêm");
        btnThem.addActionListener(e -> themNhanVien());
        buttonPanel.add(btnThem);

        JButton btnSua = new JButton("Sửa");
        btnSua.addActionListener(e -> suaNhanVien());
        buttonPanel.add(btnSua);

        JButton btnXoa = new JButton("Xóa");
        btnXoa.addActionListener(e -> xoaNhanVien());
        buttonPanel.add(btnXoa);

        JButton btnClear = new JButton("Làm mới");
        btnClear.addActionListener(e -> clearForm());
        buttonPanel.add(btnClear);

        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        // Panel tìm kiếm
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("Tìm kiếm theo tên:"));
        txtTimKiem = new JTextField(20);
        searchPanel.add(txtTimKiem);

        JButton btnTimKiem = new JButton("Tìm kiếm");
        btnTimKiem.addActionListener(e -> timKiem());
        searchPanel.add(btnTimKiem);

        mainPanel.add(searchPanel, BorderLayout.SOUTH);

        // Table
        String[] columns = {"Mã NV", "Tên nhân viên", "Số điện thoại", "Chức vụ"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                selectRow();
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        tablePanel.setBorder(BorderFactory.createTitledBorder("Danh sách nhân viên"));

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, buttonPanel, tablePanel);
        splitPane.setResizeWeight(0.3);
        mainPanel.add(splitPane, BorderLayout.CENTER);
        mainPanel.add(searchPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void loadDanhSach() {
        tableModel.setRowCount(0);
        for (NhanVien nv : nhanVienDAO.getDanhSachNhanVien()) {
            tableModel.addRow(new Object[]{
                nv.getMaNhanVien(),
                nv.getTenNhanVien(),
                nv.getSoDienThoai(),
                nv.getChucVu()
            });
        }
    }

    private void themNhanVien() {
        if (!validateInput()) return;

        NhanVien nv = new NhanVien(
            txtMa.getText().trim(),
            txtTen.getText().trim(),
            txtSDT.getText().trim(),
            txtChucVu.getText().trim()
        );

        if (nhanVienDAO.timKiemTheoMa(nv.getMaNhanVien()) != null) {
            JOptionPane.showMessageDialog(this, "Mã nhân viên đã tồn tại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        nhanVienDAO.themNhanVien(nv);
        loadDanhSach();
        clearForm();
        JOptionPane.showMessageDialog(this, "Thêm nhân viên thành công!");
    }

    private void suaNhanVien() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn nhân viên cần sửa!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!validateInput()) return;

        String maNV = tableModel.getValueAt(selectedRow, 0).toString();
        NhanVien nv = new NhanVien(
            txtMa.getText().trim(),
            txtTen.getText().trim(),
            txtSDT.getText().trim(),
            txtChucVu.getText().trim()
        );

        int index = -1;
        for (int i = 0; i < nhanVienDAO.getDanhSachNhanVien().size(); i++) {
            if (nhanVienDAO.getDanhSachNhanVien().get(i).getMaNhanVien().equals(maNV)) {
                index = i;
                break;
            }
        }

        if (index >= 0) {
            nhanVienDAO.suaNhanVien(index, nv);
            loadDanhSach();
            clearForm();
            JOptionPane.showMessageDialog(this, "Sửa nhân viên thành công!");
        }
    }

    private void xoaNhanVien() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn nhân viên cần xóa!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn xóa nhân viên này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            String maNV = tableModel.getValueAt(selectedRow, 0).toString();
            int index = -1;
            for (int i = 0; i < nhanVienDAO.getDanhSachNhanVien().size(); i++) {
                if (nhanVienDAO.getDanhSachNhanVien().get(i).getMaNhanVien().equals(maNV)) {
                    index = i;
                    break;
                }
            }

            if (index >= 0) {
                nhanVienDAO.xoaNhanVien(index);
                loadDanhSach();
                clearForm();
                JOptionPane.showMessageDialog(this, "Xóa nhân viên thành công!");
            }
        }
    }

    private void timKiem() {
        String ten = txtTimKiem.getText().trim();
        if (ten.isEmpty()) {
            loadDanhSach();
            return;
        }

        tableModel.setRowCount(0);
        for (NhanVien nv : nhanVienDAO.timKiemTheoTen(ten)) {
            tableModel.addRow(new Object[]{
                nv.getMaNhanVien(),
                nv.getTenNhanVien(),
                nv.getSoDienThoai(),
                nv.getChucVu()
            });
        }
    }

    private void selectRow() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            txtMa.setText(tableModel.getValueAt(selectedRow, 0).toString());
            txtTen.setText(tableModel.getValueAt(selectedRow, 1).toString());
            txtSDT.setText(tableModel.getValueAt(selectedRow, 2).toString());
            txtChucVu.setText(tableModel.getValueAt(selectedRow, 3).toString());
        }
    }

    private void clearForm() {
        txtMa.setText("");
        txtTen.setText("");
        txtSDT.setText("");
        txtChucVu.setText("");
        table.clearSelection();
    }

    private boolean validateInput() {
        if (txtMa.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập mã nhân viên!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (txtTen.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập tên nhân viên!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (txtSDT.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập số điện thoại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (txtChucVu.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập chức vụ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }
}

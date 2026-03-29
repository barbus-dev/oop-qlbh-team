package gui;

import dao.KhachHangDAO;
import model.KhachHang;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Giao diện quản lý khách hàng
 */
public class KhachHangFrame extends JFrame {
    private KhachHangDAO khachHangDAO;
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField txtMa, txtTen, txtSDT, txtDiaChi;

    public KhachHangFrame(KhachHangDAO khachHangDAO) {
        this.khachHangDAO = khachHangDAO;
        setTitle("Quản lý Khách hàng");
        setSize(800, 450);
        setLocationRelativeTo(null);
        initUI();
        loadDanhSach();
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel nhập liệu
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Thông tin khách hàng"));

        inputPanel.add(new JLabel("Mã khách hàng:"));
        txtMa = new JTextField();
        inputPanel.add(txtMa);

        inputPanel.add(new JLabel("Tên khách hàng:"));
        txtTen = new JTextField();
        inputPanel.add(txtTen);

        inputPanel.add(new JLabel("Số điện thoại:"));
        txtSDT = new JTextField();
        inputPanel.add(txtSDT);

        inputPanel.add(new JLabel("Địa chỉ:"));
        txtDiaChi = new JTextField();
        inputPanel.add(txtDiaChi);

        mainPanel.add(inputPanel, BorderLayout.NORTH);

        // Panel buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));

        JButton btnThem = new JButton("Thêm");
        btnThem.addActionListener(e -> themKhachHang());
        buttonPanel.add(btnThem);

        JButton btnSua = new JButton("Sửa");
        btnSua.addActionListener(e -> suaKhachHang());
        buttonPanel.add(btnSua);

        JButton btnXoa = new JButton("Xóa");
        btnXoa.addActionListener(e -> xoaKhachHang());
        buttonPanel.add(btnXoa);

        JButton btnClear = new JButton("Làm mới");
        btnClear.addActionListener(e -> clearForm());
        buttonPanel.add(btnClear);

        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        // Table
        String[] columns = {"Mã KH", "Tên khách hàng", "Số điện thoại", "Địa chỉ"};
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
        tablePanel.setBorder(BorderFactory.createTitledBorder("Danh sách khách hàng"));

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, buttonPanel, tablePanel);
        splitPane.setResizeWeight(0.3);
        mainPanel.add(splitPane, BorderLayout.CENTER);

        add(mainPanel);
    }

    private void loadDanhSach() {
        tableModel.setRowCount(0);
        for (KhachHang kh : khachHangDAO.getDanhSachKhachHang()) {
            tableModel.addRow(new Object[]{
                kh.getMaKhachHang(),
                kh.getTenKhachHang(),
                kh.getSoDienThoai(),
                kh.getDiaChi()
            });
        }
    }

    private void themKhachHang() {
        if (!validateInput()) return;

        KhachHang kh = new KhachHang(
            txtMa.getText().trim(),
            txtTen.getText().trim(),
            txtSDT.getText().trim(),
            txtDiaChi.getText().trim()
        );

        if (khachHangDAO.timKiemTheoMa(kh.getMaKhachHang()) != null) {
            JOptionPane.showMessageDialog(this, "Mã khách hàng đã tồn tại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        khachHangDAO.themKhachHang(kh);
        loadDanhSach();
        clearForm();
        JOptionPane.showMessageDialog(this, "Thêm khách hàng thành công!");
    }

    private void suaKhachHang() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn khách hàng cần sửa!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!validateInput()) return;

        String maKH = tableModel.getValueAt(selectedRow, 0).toString();
        KhachHang kh = new KhachHang(
            txtMa.getText().trim(),
            txtTen.getText().trim(),
            txtSDT.getText().trim(),
            txtDiaChi.getText().trim()
        );

        int index = -1;
        for (int i = 0; i < khachHangDAO.getDanhSachKhachHang().size(); i++) {
            if (khachHangDAO.getDanhSachKhachHang().get(i).getMaKhachHang().equals(maKH)) {
                index = i;
                break;
            }
        }

        if (index >= 0) {
            khachHangDAO.suaKhachHang(index, kh);
            loadDanhSach();
            clearForm();
            JOptionPane.showMessageDialog(this, "Sửa khách hàng thành công!");
        }
    }

    private void xoaKhachHang() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn khách hàng cần xóa!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn xóa khách hàng này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            String maKH = tableModel.getValueAt(selectedRow, 0).toString();
            int index = -1;
            for (int i = 0; i < khachHangDAO.getDanhSachKhachHang().size(); i++) {
                if (khachHangDAO.getDanhSachKhachHang().get(i).getMaKhachHang().equals(maKH)) {
                    index = i;
                    break;
                }
            }

            if (index >= 0) {
                khachHangDAO.xoaKhachHang(index);
                loadDanhSach();
                clearForm();
                JOptionPane.showMessageDialog(this, "Xóa khách hàng thành công!");
            }
        }
    }

    private void selectRow() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            txtMa.setText(tableModel.getValueAt(selectedRow, 0).toString());
            txtTen.setText(tableModel.getValueAt(selectedRow, 1).toString());
            txtSDT.setText(tableModel.getValueAt(selectedRow, 2).toString());
            txtDiaChi.setText(tableModel.getValueAt(selectedRow, 3).toString());
        }
    }

    private void clearForm() {
        txtMa.setText("");
        txtTen.setText("");
        txtSDT.setText("");
        txtDiaChi.setText("");
        table.clearSelection();
    }

    private boolean validateInput() {
        if (txtMa.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập mã khách hàng!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (txtTen.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập tên khách hàng!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (txtSDT.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập số điện thoại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (txtDiaChi.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập địa chỉ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }
}

package gui;

import dao.TaiKhoanDAO;
import model.TaiKhoan;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Giao diện quản lý tài khoản
 */
public class TaiKhoanFrame extends JFrame {
    private TaiKhoanDAO taiKhoanDAO;
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField txtTenDangNhap, txtMatKhau, txtVaiTro;

    public TaiKhoanFrame(TaiKhoanDAO taiKhoanDAO) {
        this.taiKhoanDAO = taiKhoanDAO;
        setTitle("Quản lý Tài khoản");
        setSize(700, 450);
        setLocationRelativeTo(null);
        initUI();
        loadDanhSach();
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel nhập liệu
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Thông tin tài khoản"));

        inputPanel.add(new JLabel("Tên đăng nhập:"));
        txtTenDangNhap = new JTextField();
        inputPanel.add(txtTenDangNhap);

        inputPanel.add(new JLabel("Mật khẩu:"));
        txtMatKhau = new JTextField();
        inputPanel.add(txtMatKhau);

        inputPanel.add(new JLabel("Vai trò:"));
        txtVaiTro = new JTextField();
        inputPanel.add(txtVaiTro);

        mainPanel.add(inputPanel, BorderLayout.NORTH);

        // Panel buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));

        JButton btnThem = new JButton("Thêm");
        btnThem.addActionListener(e -> themTaiKhoan());
        buttonPanel.add(btnThem);

        JButton btnSua = new JButton("Sửa");
        btnSua.addActionListener(e -> suaTaiKhoan());
        buttonPanel.add(btnSua);

        JButton btnXoa = new JButton("Xóa");
        btnXoa.addActionListener(e -> xoaTaiKhoan());
        buttonPanel.add(btnXoa);

        JButton btnClear = new JButton("Làm mới");
        btnClear.addActionListener(e -> clearForm());
        buttonPanel.add(btnClear);

        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        // Table
        String[] columns = {"Tên đăng nhập", "Mật khẩu", "Vai trò"};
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
        tablePanel.setBorder(BorderFactory.createTitledBorder("Danh sách tài khoản"));

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, buttonPanel, tablePanel);
        splitPane.setResizeWeight(0.3);
        mainPanel.add(splitPane, BorderLayout.CENTER);

        add(mainPanel);
    }

    private void loadDanhSach() {
        tableModel.setRowCount(0);
        for (TaiKhoan tk : taiKhoanDAO.getDanhSachTaiKhoan()) {
            tableModel.addRow(new Object[]{
                tk.getTenDangNhap(),
                tk.getMatKhau(),
                tk.getVaiTro()
            });
        }
    }

    private void themTaiKhoan() {
        if (!validateInput()) return;

        TaiKhoan tk = new TaiKhoan(
            txtTenDangNhap.getText().trim(),
            txtMatKhau.getText().trim(),
            txtVaiTro.getText().trim()
        );

        if (taiKhoanDAO.timKiem(tk.getTenDangNhap()) != null) {
            JOptionPane.showMessageDialog(this, "Tên đăng nhập đã tồn tại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        taiKhoanDAO.themTaiKhoan(tk);
        loadDanhSach();
        clearForm();
        JOptionPane.showMessageDialog(this, "Thêm tài khoản thành công!");
    }

    private void suaTaiKhoan() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn tài khoản cần sửa!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!validateInput()) return;

        String tenDN = tableModel.getValueAt(selectedRow, 0).toString();
        TaiKhoan tk = new TaiKhoan(
            txtTenDangNhap.getText().trim(),
            txtMatKhau.getText().trim(),
            txtVaiTro.getText().trim()
        );

        int index = -1;
        for (int i = 0; i < taiKhoanDAO.getDanhSachTaiKhoan().size(); i++) {
            if (taiKhoanDAO.getDanhSachTaiKhoan().get(i).getTenDangNhap().equals(tenDN)) {
                index = i;
                break;
            }
        }

        if (index >= 0) {
            taiKhoanDAO.suaTaiKhoan(index, tk);
            loadDanhSach();
            clearForm();
            JOptionPane.showMessageDialog(this, "Sửa tài khoản thành công!");
        }
    }

    private void xoaTaiKhoan() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn tài khoản cần xóa!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn xóa tài khoản này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            String tenDN = tableModel.getValueAt(selectedRow, 0).toString();
            int index = -1;
            for (int i = 0; i < taiKhoanDAO.getDanhSachTaiKhoan().size(); i++) {
                if (taiKhoanDAO.getDanhSachTaiKhoan().get(i).getTenDangNhap().equals(tenDN)) {
                    index = i;
                    break;
                }
            }

            if (index >= 0) {
                taiKhoanDAO.xoaTaiKhoan(index);
                loadDanhSach();
                clearForm();
                JOptionPane.showMessageDialog(this, "Xóa tài khoản thành công!");
            }
        }
    }

    private void selectRow() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            txtTenDangNhap.setText(tableModel.getValueAt(selectedRow, 0).toString());
            txtMatKhau.setText(tableModel.getValueAt(selectedRow, 1).toString());
            txtVaiTro.setText(tableModel.getValueAt(selectedRow, 2).toString());
        }
    }

    private void clearForm() {
        txtTenDangNhap.setText("");
        txtMatKhau.setText("");
        txtVaiTro.setText("");
        table.clearSelection();
    }

    private boolean validateInput() {
        if (txtTenDangNhap.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập tên đăng nhập!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (txtMatKhau.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập mật khẩu!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (txtVaiTro.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập vai trò!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }
}

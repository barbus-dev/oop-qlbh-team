package gui;

import dao.SanPhamDAO;
import model.SanPham;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Giao diện quản lý sản phẩm
 */
public class SanPhamFrame extends JFrame {
    private SanPhamDAO sanPhamDAO;
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField txtMa, txtTen, txtDonGia, txtSoLuong, txtTimKiem;

    public SanPhamFrame(SanPhamDAO sanPhamDAO) {
        this.sanPhamDAO = sanPhamDAO;
        setTitle("Quản lý Sản phẩm");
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
        inputPanel.setBorder(BorderFactory.createTitledBorder("Thông tin sản phẩm"));

        inputPanel.add(new JLabel("Mã sản phẩm:"));
        txtMa = new JTextField();
        inputPanel.add(txtMa);

        inputPanel.add(new JLabel("Tên sản phẩm:"));
        txtTen = new JTextField();
        inputPanel.add(txtTen);

        inputPanel.add(new JLabel("Đơn giá:"));
        txtDonGia = new JTextField();
        inputPanel.add(txtDonGia);

        inputPanel.add(new JLabel("Số lượng:"));
        txtSoLuong = new JTextField();
        inputPanel.add(txtSoLuong);

        mainPanel.add(inputPanel, BorderLayout.NORTH);

        // Panel buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));

        JButton btnThem = new JButton("Thêm");
        btnThem.addActionListener(e -> themSanPham());
        buttonPanel.add(btnThem);

        JButton btnSua = new JButton("Sửa");
        btnSua.addActionListener(e -> suaSanPham());
        buttonPanel.add(btnSua);

        JButton btnXoa = new JButton("Xóa");
        btnXoa.addActionListener(e -> xoaSanPham());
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
        String[] columns = {"Mã SP", "Tên sản phẩm", "Đơn giá", "Số lượng"};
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
        tablePanel.setBorder(BorderFactory.createTitledBorder("Danh sách sản phẩm"));

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, buttonPanel, tablePanel);
        splitPane.setResizeWeight(0.3);
        mainPanel.add(splitPane, BorderLayout.CENTER);
        mainPanel.add(searchPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void loadDanhSach() {
        tableModel.setRowCount(0);
        for (SanPham sp : sanPhamDAO.getDanhSachSanPham()) {
            tableModel.addRow(new Object[]{
                sp.getMaSanPham(),
                sp.getTenSanPham(),
                sp.getDonGia(),
                sp.getSoLuong()
            });
        }
    }

    private void themSanPham() {
        if (!validateInput()) return;

        try {
            SanPham sp = new SanPham(
                txtMa.getText().trim(),
                txtTen.getText().trim(),
                Double.parseDouble(txtDonGia.getText().trim()),
                Integer.parseInt(txtSoLuong.getText().trim())
            );

            if (sanPhamDAO.timKiemTheoMa(sp.getMaSanPham()) != null) {
                JOptionPane.showMessageDialog(this, "Mã sản phẩm đã tồn tại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            sanPhamDAO.themSanPham(sp);
            loadDanhSach();
            clearForm();
            JOptionPane.showMessageDialog(this, "Thêm sản phẩm thành công!");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Đơn giá và số lượng phải là số!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void suaSanPham() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn sản phẩm cần sửa!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!validateInput()) return;

        try {
            String maSP = tableModel.getValueAt(selectedRow, 0).toString();
            SanPham sp = new SanPham(
                txtMa.getText().trim(),
                txtTen.getText().trim(),
                Double.parseDouble(txtDonGia.getText().trim()),
                Integer.parseInt(txtSoLuong.getText().trim())
            );

            int index = -1;
            for (int i = 0; i < sanPhamDAO.getDanhSachSanPham().size(); i++) {
                if (sanPhamDAO.getDanhSachSanPham().get(i).getMaSanPham().equals(maSP)) {
                    index = i;
                    break;
                }
            }

            if (index >= 0) {
                sanPhamDAO.suaSanPham(index, sp);
                loadDanhSach();
                clearForm();
                JOptionPane.showMessageDialog(this, "Sửa sản phẩm thành công!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Đơn giá và số lượng phải là số!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void xoaSanPham() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn sản phẩm cần xóa!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn xóa sản phẩm này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            String maSP = tableModel.getValueAt(selectedRow, 0).toString();
            int index = -1;
            for (int i = 0; i < sanPhamDAO.getDanhSachSanPham().size(); i++) {
                if (sanPhamDAO.getDanhSachSanPham().get(i).getMaSanPham().equals(maSP)) {
                    index = i;
                    break;
                }
            }

            if (index >= 0) {
                sanPhamDAO.xoaSanPham(index);
                loadDanhSach();
                clearForm();
                JOptionPane.showMessageDialog(this, "Xóa sản phẩm thành công!");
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
        for (SanPham sp : sanPhamDAO.timKiemTheoTen(ten)) {
            tableModel.addRow(new Object[]{
                sp.getMaSanPham(),
                sp.getTenSanPham(),
                sp.getDonGia(),
                sp.getSoLuong()
            });
        }
    }

    private void selectRow() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            txtMa.setText(tableModel.getValueAt(selectedRow, 0).toString());
            txtTen.setText(tableModel.getValueAt(selectedRow, 1).toString());
            txtDonGia.setText(tableModel.getValueAt(selectedRow, 2).toString());
            txtSoLuong.setText(tableModel.getValueAt(selectedRow, 3).toString());
        }
    }

    private void clearForm() {
        txtMa.setText("");
        txtTen.setText("");
        txtDonGia.setText("");
        txtSoLuong.setText("");
        table.clearSelection();
    }

    private boolean validateInput() {
        if (txtMa.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập mã sản phẩm!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (txtTen.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập tên sản phẩm!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (txtDonGia.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đơn giá!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (txtSoLuong.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập số lượng!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }
}

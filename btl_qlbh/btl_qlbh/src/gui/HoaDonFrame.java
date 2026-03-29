package gui;
import dao.*;
import model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Giao diện quản lý hóa đơn CẢI TIẾN - UI ĐÃ REDESIGN
 * Giỏ hàng + Mã giảm giá + Thanh toán + Xuất file
 */
public class HoaDonFrame extends JFrame {
    private HoaDonDAO hoaDonDAO;
    private KhachHangDAO khachHangDAO;
    private NhanVienDAO nhanVienDAO;
    private SanPhamDAO sanPhamDAO;
    private XuatFileDAO xuatFileDAO;
    private MaGiamGiaDAO maGiamGiaDAO;

    // Models
    private DefaultTableModel tableGioHangModel;
    private DefaultTableModel tableLichSuModel;

    // Components - Thông tin hóa đơn
    private JTextField txtMaHD;
    private JComboBox<KhachHang> cbKhachHang;
    private JComboBox<NhanVien> cbNhanVien;

    // Components - Chọn sản phẩm
    private JComboBox<SanPham> cbSanPham;
    private JTextField txtSoLuong;

    // Components - Giỏ hàng
    private JTable tableGioHang;
    private JTextField txtTongTien;
    private GioHang gioHang;

    // Components - Thanh toán (REDESIGNED)
    private JTextField txtMaGiamGia;
    private JLabel lblTienGiamGia;
    private JLabel lblThanhTien;
    private JComboBox<String> cbPhuongThucTT;
    private JTextField txtTienKhachDua;
    private JLabel lblTienThua;
    private MaGiamGia maGiamGiaDangChon;

    // Components - Lịch sử
    private JTable tableLichSu;

    public HoaDonFrame(HoaDonDAO hoaDonDAO, KhachHangDAO khachHangDAO,
                       NhanVienDAO nhanVienDAO, SanPhamDAO sanPhamDAO) {
        this.hoaDonDAO = hoaDonDAO;
        this.khachHangDAO = khachHangDAO;
        this.nhanVienDAO = nhanVienDAO;
        this.sanPhamDAO = sanPhamDAO;
        this.xuatFileDAO = new XuatFileDAO();
        this.maGiamGiaDAO = new MaGiamGiaDAO();
        this.gioHang = new GioHang();
        this.maGiamGiaDangChon = null;

        setTitle("💰 HỆ THỐNG QUẢN LÝ HÓA ĐƠN - THANH TOÁN");
        setSize(1500, 900);
        setLocationRelativeTo(null);
        initUI();
        loadDanhSachHoaDon();
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(new Color(245, 245, 245));

        // ===== TOP PANEL: Thông tin hóa đơn =====
        JPanel infoPanel = createInfoPanel();
        mainPanel.add(infoPanel, BorderLayout.NORTH);

        // ===== CENTER PANEL: Main Content =====
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBackground(new Color(245, 245, 245));

        // Panel TRÁI: Sản phẩm + Giỏ hàng
        JPanel leftPanel = createLeftPanel();
        centerPanel.add(leftPanel, BorderLayout.CENTER);

        // Panel PHẢI: Thanh toán (REDESIGNED - TO HƠN)
        JPanel rightPanel = createPaymentPanel();
        centerPanel.add(rightPanel, BorderLayout.EAST);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // ===== BOTTOM PANEL: Nút chức năng =====
        JPanel buttonPanel = createButtonPanel();
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        // ===== BOTTOM-MOST: Lịch sử =====
        JPanel historyPanel = createHistoryPanel();
        mainPanel.add(historyPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    /**
     * Panel thông tin hóa đơn
     */
    private JPanel createInfoPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 3, 10, 5));
        panel.setBorder(BorderFactory.createTitledBorder("📋 THÔNG TIN HÓA ĐƠN"));
        panel.setBackground(Color.WHITE);
        panel.setPreferredSize(new Dimension(-1, 80));

        // Mã hóa đơn
        JPanel p1 = new JPanel(new BorderLayout(5, 5));
        p1.setOpaque(false);
        p1.add(new JLabel("Mã HD:"), BorderLayout.NORTH);
        txtMaHD = new JTextField();
        txtMaHD.setText("HD" + System.currentTimeMillis() % 10000);
        txtMaHD.setFont(new Font("Arial", Font.BOLD, 14));
        p1.add(txtMaHD, BorderLayout.CENTER);

        // Khách hàng
        JPanel p2 = new JPanel(new BorderLayout(5, 5));
        p2.setOpaque(false);
        p2.add(new JLabel("Khách hàng:"), BorderLayout.NORTH);
        cbKhachHang = new JComboBox<>();
        for (KhachHang kh : khachHangDAO.getDanhSachKhachHang()) {
            cbKhachHang.addItem(kh);
        }
        cbKhachHang.setFont(new Font("Arial", Font.PLAIN, 13));
        p2.add(cbKhachHang, BorderLayout.CENTER);

        // Nhân viên
        JPanel p3 = new JPanel(new BorderLayout(5, 5));
        p3.setOpaque(false);
        p3.add(new JLabel("Nhân viên:"), BorderLayout.NORTH);
        cbNhanVien = new JComboBox<>();
        for (NhanVien nv : nhanVienDAO.getDanhSachNhanVien()) {
            cbNhanVien.addItem(nv);
        }
        cbNhanVien.setFont(new Font("Arial", Font.PLAIN, 13));
        p3.add(cbNhanVien, BorderLayout.CENTER);

        panel.add(p1);
        panel.add(p2);
        panel.add(p3);

        return panel;
    }

    /**
     * Panel bên trái: Sản phẩm + Giỏ hàng
     */
    private JPanel createLeftPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(new Color(245, 245, 245));

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT);

        // ===== PANEL CHỌN SẢN PHẨM =====
        JPanel selectPanel = new JPanel(new BorderLayout(10, 10));
        selectPanel.setBorder(BorderFactory.createTitledBorder("🛒 CHỌN SẢN PHẨM"));
        selectPanel.setBackground(Color.WHITE);
        selectPanel.setPreferredSize(new Dimension(-1, 220));

        // Input panel
        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        inputPanel.setBackground(Color.WHITE);

        inputPanel.add(createLabel("Sản phẩm:"));
        cbSanPham = new JComboBox<>();
        for (SanPham sp : sanPhamDAO.getDanhSachSanPham()) {
            cbSanPham.addItem(sp);
        }
        cbSanPham.setFont(new Font("Arial", Font.PLAIN, 13));
        inputPanel.add(cbSanPham);

        inputPanel.add(createLabel("Số lượng:"));
        txtSoLuong = new JTextField("1");
        txtSoLuong.setFont(new Font("Arial", Font.BOLD, 14));
        inputPanel.add(txtSoLuong);

        selectPanel.add(inputPanel, BorderLayout.NORTH);

        // Info panel
        JTextArea txtInfoSP = new JTextArea(2, 20);
        txtInfoSP.setEditable(false);
        txtInfoSP.setBackground(new Color(240, 248, 255));
        txtInfoSP.setFont(new Font("Arial", Font.ITALIC, 12));
        cbSanPham.addActionListener(e -> updateInfoSP(txtInfoSP));
        updateInfoSP(txtInfoSP);

        selectPanel.add(txtInfoSP, BorderLayout.CENTER);

        // Button
        JButton btnThemVaoGio = new JButton("➕ THÊM VÀO GIỎ");
        btnThemVaoGio.setFont(new Font("Arial", Font.BOLD, 15));
        btnThemVaoGio.setBackground(new Color(0, 120, 215));
        btnThemVaoGio.setForeground(Color.WHITE);
        btnThemVaoGio.setFocusPainted(false);
        btnThemVaoGio.addActionListener(e -> themVaoGio());
        selectPanel.add(btnThemVaoGio, BorderLayout.SOUTH);

        // ===== PANEL GIỎ HÀNG =====
        JPanel cartPanel = new JPanel(new BorderLayout(5, 5));
        cartPanel.setBorder(BorderFactory.createTitledBorder("🛍️ GIỎ HÀNG"));
        cartPanel.setBackground(Color.WHITE);

        String[] cartColumns = {"STT", "Sản phẩm", "ĐG", "SL", "Thành tiền"};
        tableGioHangModel = new DefaultTableModel(cartColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tableGioHang = new JTable(tableGioHangModel);
        tableGioHang.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tableGioHang.setRowHeight(28);
        tableGioHang.setFont(new Font("Arial", Font.PLAIN, 13));

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        tableGioHang.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        tableGioHang.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
        tableGioHang.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);

        DefaultTableCellRenderer rightRenderer = new DefaultTableCellRenderer();
        rightRenderer.setHorizontalAlignment(SwingConstants.RIGHT);
        tableGioHang.getColumnModel().getColumn(4).setCellRenderer(rightRenderer);

        JScrollPane scrollCart = new JScrollPane(tableGioHang);
        cartPanel.add(scrollCart, BorderLayout.CENTER);

        // Cart buttons
        JPanel cartButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        cartButtonPanel.setBackground(Color.WHITE);

        JButton btnXoaKhoiGio = new JButton("❌ Xóa");
        btnXoaKhoiGio.setFont(new Font("Arial", Font.BOLD, 12));
        btnXoaKhoiGio.addActionListener(e -> xoaKhoiGio());
        cartButtonPanel.add(btnXoaKhoiGio);

        JButton btnXoaTatCa = new JButton("🗑️ Xóa tất cả");
        btnXoaTatCa.setFont(new Font("Arial", Font.BOLD, 12));
        btnXoaTatCa.addActionListener(e -> xoaTatCaGio());
        cartButtonPanel.add(btnXoaTatCa);

        cartPanel.add(cartButtonPanel, BorderLayout.SOUTH);

        splitPane.setTopComponent(selectPanel);
        splitPane.setBottomComponent(cartPanel);
        splitPane.setResizeWeight(0.4);

        panel.add(splitPane, BorderLayout.CENTER);

        return panel;
    }

    /**
     * Panel thanh toán - REDESIGNED LỚN VÀ RÕ RÀNG HƠN
     */
    private JPanel createPaymentPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("💳 THANH TOÁN"));
        panel.setBackground(Color.WHITE);
        panel.setPreferredSize(new Dimension(450, -1));

        JPanel mainPayPanel = new JPanel(new BorderLayout(10, 10));
        mainPayPanel.setBackground(Color.WHITE);

        // ===== PANEL TỔNG TIỀN =====
        JPanel totalPanel = new JPanel(new BorderLayout(10, 10));
        totalPanel.setBackground(new Color(240, 248, 255));
        totalPanel.setBorder(BorderFactory.createLineBorder(new Color(0, 120, 215), 2));

        JLabel lblTong = new JLabel("TỔNG TIỀN:", SwingConstants.RIGHT);
        lblTong.setFont(new Font("Arial", Font.BOLD, 18));
        totalPanel.add(lblTong, BorderLayout.WEST);

        txtTongTien = new JTextField("0 VND");
        txtTongTien.setEditable(false);
        txtTongTien.setFont(new Font("Arial", Font.BOLD, 24));
        txtTongTien.setHorizontalAlignment(SwingConstants.RIGHT);
        txtTongTien.setForeground(new Color(220, 20, 60));
        totalPanel.add(txtTongTien, BorderLayout.CENTER);

        mainPayPanel.add(totalPanel, BorderLayout.NORTH);

        // ===== PANEL MÃ GIẢM GIÁ =====
        JPanel discountPanel = new JPanel(new BorderLayout(10, 10));
        discountPanel.setBackground(new Color(255, 245, 230));
        discountPanel.setBorder(BorderFactory.createTitledBorder("🎟️ MÃ GIẢM GIÁ"));
        discountPanel.setPreferredSize(new Dimension(-1, 100));

        JPanel maGGInput = new JPanel(new BorderLayout(10, 5));
        maGGInput.setBackground(new Color(255, 245, 230));

        txtMaGiamGia = new JTextField();
        txtMaGiamGia.setFont(new Font("Arial", Font.BOLD, 14));
        txtMaGiamGia.setToolTipText("Nhập mã giảm giá (VD: SALE10, SALE20, VIP30)");

        JPanel maGGButtons = new JPanel(new GridLayout(2, 1, 5, 5));
        maGGButtons.setBackground(new Color(255, 245, 230));

        JButton btnApDung = new JButton("Áp dụng");
        btnApDung.setFont(new Font("Arial", Font.BOLD, 12));
        btnApDung.setBackground(new Color(40, 167, 69));
        btnApDung.setForeground(Color.WHITE);
        btnApDung.setFocusPainted(false);
        btnApDung.addActionListener(e -> apDungMaGiamGia());
        maGGButtons.add(btnApDung);

        JButton btnHuy = new JButton("Hủy");
        btnHuy.setFont(new Font("Arial", Font.BOLD, 12));
        btnHuy.setBackground(new Color(220, 53, 69));
        btnHuy.setForeground(Color.WHITE);
        btnHuy.setFocusPainted(false);
        btnHuy.addActionListener(e -> huyMaGiamGia());
        maGGButtons.add(btnHuy);

        maGGInput.add(txtMaGiamGia, BorderLayout.CENTER);
        maGGInput.add(maGGButtons, BorderLayout.EAST);

        discountPanel.add(maGGInput, BorderLayout.NORTH);

        lblTienGiamGia = new JLabel("0 VND", SwingConstants.RIGHT);
        lblTienGiamGia.setFont(new Font("Arial", Font.BOLD, 20));
        lblTienGiamGia.setForeground(new Color(220, 20, 60));
        discountPanel.add(lblTienGiamGia, BorderLayout.CENTER);

        mainPayPanel.add(discountPanel, BorderLayout.CENTER);

        // ===== PANEL THANH TOÁN =====
        JPanel payDetailsPanel = new JPanel(new GridLayout(5, 1, 10, 10));
        payDetailsPanel.setBackground(Color.WHITE);
        payDetailsPanel.setBorder(BorderFactory.createTitledBorder("💵 CHI TIẾT THANH TOÁN"));

        // Thành tiền
        JPanel pThanhTien = new JPanel(new BorderLayout(5, 5));
        pThanhTien.setBackground(Color.WHITE);
        pThanhTien.add(new JLabel("Thành tiền:"), BorderLayout.WEST);
        lblThanhTien = new JLabel("0 VND", SwingConstants.RIGHT);
        lblThanhTien.setFont(new Font("Arial", Font.BOLD, 28));
        lblThanhTien.setForeground(new Color(0, 150, 0));
        pThanhTien.add(lblThanhTien, BorderLayout.CENTER);
        payDetailsPanel.add(pThanhTien);

        // Phương thức thanh toán
        JPanel pPTTT = new JPanel(new BorderLayout(5, 5));
        pPTTT.setBackground(Color.WHITE);
        pPTTT.add(new JLabel("Phương thức:"), BorderLayout.WEST);
        cbPhuongThucTT = new JComboBox<>(new String[]{"💵 Tiền mặt", "🏦 Chuyển khoản", "💳 Thẻ tín dụng"});
        cbPhuongThucTT.setFont(new Font("Arial", Font.PLAIN, 14));
        pPTTT.add(cbPhuongThucTT, BorderLayout.CENTER);
        payDetailsPanel.add(pPTTT);

        // Tiền khách đưa
        JPanel pTienKhach = new JPanel(new BorderLayout(5, 5));
        pTienKhach.setBackground(Color.WHITE);
        pTienKhach.add(new JLabel("Tiền khách đưa:"), BorderLayout.WEST);
        txtTienKhachDua = new JTextField();
        txtTienKhachDua.setFont(new Font("Arial", Font.BOLD, 16));
        txtTienKhachDua.setHorizontalAlignment(SwingConstants.RIGHT);
        txtTienKhachDua.setToolTipText("Nhập số tiền khách đưa");
        txtTienKhachDua.addActionListener(e -> tinhTienThua());
        pTienKhach.add(txtTienKhachDua, BorderLayout.CENTER);
        payDetailsPanel.add(pTienKhach);

        // Tiền thừa
        JPanel pTienThua = new JPanel(new BorderLayout(5, 5));
        pTienThua.setBackground(Color.WHITE);
        pTienThua.add(new JLabel("Tiền thừa:"), BorderLayout.WEST);
        lblTienThua = new JLabel("0 VND", SwingConstants.RIGHT);
        lblTienThua.setFont(new Font("Arial", Font.BOLD, 22));
        lblTienThua.setForeground(new Color(255, 140, 0));
        pTienThua.add(lblTienThua, BorderLayout.CENTER);
        payDetailsPanel.add(pTienThua);

        // Nút thanh toán
        JButton btnThanhToan = new JButton("💵 THANH TOÁN");
        btnThanhToan.setFont(new Font("Arial", Font.BOLD, 20));
        btnThanhToan.setBackground(new Color(0, 150, 0));
        btnThanhToan.setForeground(Color.WHITE);
        btnThanhToan.setFocusPainted(false);
        btnThanhToan.setPreferredSize(new Dimension(-1, 60));
        btnThanhToan.addActionListener(e -> thanhToan());
        payDetailsPanel.add(btnThanhToan);

        mainPayPanel.add(payDetailsPanel, BorderLayout.SOUTH);

        panel.add(mainPayPanel, BorderLayout.CENTER);

        return panel;
    }

    /**
     * Panel lịch sử đơn hàng
     */
    private JPanel createHistoryPanel() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("📜 LỊCH SỬ ĐƠN HÀNG"));
        panel.setBackground(Color.WHITE);
        panel.setPreferredSize(new Dimension(-1, 150));

        String[] historyColumns = {"Mã HD", "Khách hàng", "NV", "Ngày lập", "Tổng tiền", "PTTT", "Mã GG", "Thành tiền"};
        tableLichSuModel = new DefaultTableModel(historyColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tableLichSu = new JTable(tableLichSuModel);
        tableLichSu.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tableLichSu.setRowHeight(25);
        tableLichSu.setFont(new Font("Arial", Font.PLAIN, 12));

        JScrollPane scrollHistory = new JScrollPane(tableLichSu);
        panel.add(scrollHistory, BorderLayout.CENTER);

        return panel;
    }

    /**
     * Panel nút chức năng
     */
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        panel.setBackground(new Color(245, 245, 245));
        panel.setPreferredSize(new Dimension(-1, 60));

        JButton btnXuatFile = new JButton("📄 Xuất Lịch Sử");
        btnXuatFile.setFont(new Font("Arial", Font.BOLD, 14));
        btnXuatFile.addActionListener(e -> xuatFileTXT());
        panel.add(btnXuatFile);

        JButton btnDanhSachGG = new JButton("🎟️ Danh Sách Mã GG");
        btnDanhSachGG.setFont(new Font("Arial", Font.BOLD, 14));
        btnDanhSachGG.addActionListener(e -> hienThiDanhSachMaGG());
        panel.add(btnDanhSachGG);

        JButton btnLamMoi = new JButton("🔄 Làm Mới");
        btnLamMoi.setFont(new Font("Arial", Font.BOLD, 14));
        btnLamMoi.addActionListener(e -> lamMoi());
        panel.add(btnLamMoi);

        return panel;
    }

    // ==================== HELPER METHODS ====================

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 13));
        return label;
    }

    private void updateInfoSP(JTextArea txtInfoSP) {
        SanPham sp = (SanPham) cbSanPham.getSelectedItem();
        if (sp != null) {
            txtInfoSP.setText(String.format("💰 Đơn giá: %,.0f VND\n📦 Tồn kho: %d",
                sp.getDonGia(), sp.getSoLuong()));
        }
    }

    // ==================== PHƯƠNG THỨC XỬ LÝ ====================

    private void themVaoGio() {
        SanPham sp = (SanPham) cbSanPham.getSelectedItem();
        if (sp == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn sản phẩm!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int soLuong = Integer.parseInt(txtSoLuong.getText().trim());
            if (soLuong <= 0) {
                JOptionPane.showMessageDialog(this, "Số lượng phải > 0!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (soLuong > sp.getSoLuong()) {
                JOptionPane.showMessageDialog(this,
                    "Vượt quá tồn kho! (Tồn: " + sp.getSoLuong() + ")",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            gioHang.themSanPham(sp, soLuong);
            loadGioHang();
            updateTongTien();
            txtSoLuong.setText("1");
            txtSoLuong.requestFocus();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Số lượng phải là số!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void xoaKhoiGio() {
        int selectedRow = tableGioHang.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Chọn sản phẩm cần xóa!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
            "Xóa sản phẩm này?", "Xác nhận", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            gioHang.xoaSanPham(selectedRow);
            loadGioHang();
            updateTongTien();
        }
    }

    private void xoaTatCaGio() {
        if (gioHang.laTrong()) {
            JOptionPane.showMessageDialog(this, "Giỏ hàng trống!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
            "Xóa toàn bộ giỏ?", "Xác nhận", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            gioHang.xoaTatCa();
            loadGioHang();
            updateTongTien();
        }
    }

    private void loadGioHang() {
        tableGioHangModel.setRowCount(0);
        int stt = 1;
        for (MucGioHang muc : gioHang.getDanhSachMuc()) {
            tableGioHangModel.addRow(new Object[]{
                stt++,
                muc.getSanPham().getTenSanPham(),
                String.format("%,.0f", muc.getSanPham().getDonGia()),
                muc.getSoLuong(),
                String.format("%,.0f", muc.getThanhTien())
            });
        }
    }

    private void updateTongTien() {
        double tong = gioHang.getTongTien();
        txtTongTien.setText(String.format("%,.0f VND", tong));

        if (maGiamGiaDangChon != null) {
            double tienGiam = maGiamGiaDangChon.tinhTienGiam(tong);
            double thanhTien = tong - tienGiam;
            lblTienGiamGia.setText(String.format("-%,.0f VND (%d%%)", tienGiam, maGiamGiaDangChon.getPhanTramGiam()));
            lblThanhTien.setText(String.format("%,.0f VND", thanhTien));
            tinhTienThua();
        } else {
            lblTienGiamGia.setText("0 VND");
            lblThanhTien.setText(String.format("%,.0f VND", tong));
            tinhTienThua();
        }
    }

    private void apDungMaGiamGia() {
        String code = txtMaGiamGia.getText().trim().toUpperCase();

        if (code.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nhập mã giảm giá!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        MaGiamGia maGG = maGiamGiaDAO.timKiemTheoCode(code);

        if (maGG == null) {
            JOptionPane.showMessageDialog(this, "❌ Mã không tồn tại!\n\nGợi ý: SALE10, SALE20, SALE50, VIP30",
                "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!maGG.isHoatDong()) {
            JOptionPane.showMessageDialog(this, "❌ Mã đã bị khóa!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (maGG.isDaSuDung()) {
            JOptionPane.showMessageDialog(this, "❌ Mã đã được sử dụng!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        maGiamGiaDangChon = maGG;
        double tong = gioHang.getTongTien();
        double tienGiam = maGG.tinhTienGiam(tong);
        double thanhTien = tong - tienGiam;

        lblTienGiamGia.setText(String.format("-%,.0f VND (%d%%)", tienGiam, maGG.getPhanTramGiam()));
        lblThanhTien.setText(String.format("%,.0f VND", thanhTien));

        tinhTienThua();

        JOptionPane.showMessageDialog(this,
            "✅ Áp dụng thành công!\n\n" + maGG.getTenCode() + " - Giảm " + maGG.getPhanTramGiam() + "%",
            "Thành công", JOptionPane.INFORMATION_MESSAGE);
    }

    private void huyMaGiamGia() {
        maGiamGiaDangChon = null;
        txtMaGiamGia.setText("");
        lblTienGiamGia.setText("0 VND");

        double tong = gioHang.getTongTien();
        lblThanhTien.setText(String.format("%,.0f VND", tong));

        tinhTienThua();
    }

    private void tinhTienThua() {
        try {
            String thanhTienStr = lblThanhTien.getText().replace(" VND", "").replace(",", "").trim();
            double thanhTien = Double.parseDouble(thanhTienStr);

            String tienKhachDuaStr = txtTienKhachDua.getText().replace(",", "").trim();
            if (tienKhachDuaStr.isEmpty()) {
                lblTienThua.setText("0 VND");
                lblTienThua.setForeground(new Color(255, 140, 0));
                return;
            }

            double tienKhachDua = Double.parseDouble(tienKhachDuaStr);
            double tienThua = tienKhachDua - thanhTien;

            if (tienThua >= 0) {
                lblTienThua.setText(String.format("%,.0f VND", tienThua));
                lblTienThua.setForeground(new Color(0, 150, 0));
            } else {
                lblTienThua.setText(String.format("❌ Thiếu %,.0f VND", Math.abs(tienThua)));
                lblTienThua.setForeground(new Color(220, 20, 60));
            }
        } catch (NumberFormatException ex) {
            lblTienThua.setText("0 VND");
            lblTienThua.setForeground(new Color(255, 140, 0));
        }
    }

    private void thanhToan() {
        if (txtMaHD.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nhập mã hóa đơn!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (cbKhachHang.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Chọn khách hàng!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (cbNhanVien.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Chọn nhân viên!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (gioHang.laTrong()) {
            JOptionPane.showMessageDialog(this, "Giỏ hàng trống!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Kiểm tra tiền
        try {
            String thanhTienStr = lblThanhTien.getText().replace(" VND", "").replace(",", "").replace("❌ Thiếu ", "").trim();
            double thanhTien = Double.parseDouble(thanhTienStr);

            String tienKhachDuaStr = txtTienKhachDua.getText().replace(",", "").trim();
            if (!tienKhachDuaStr.isEmpty()) {
                double tienKhachDua = Double.parseDouble(tienKhachDuaStr);
                if (tienKhachDua < thanhTien) {
                    JOptionPane.showMessageDialog(this,
                        "❌ Tiền chưa đủ!\n\nThành tiền: " + lblThanhTien.getText() +
                        "\nTiền đưa: " + String.format("%,.0f VND", tienKhachDua) +
                        "\nThiếu: " + String.format("%,.0f VND", thanhTien - tienKhachDua),
                        "Lỗi", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
        } catch (NumberFormatException ex) {
            // Bỏ qua
        }

        int confirm = JOptionPane.showConfirmDialog(this,
            "✅ Xác nhận thanh toán?",
            "Thanh toán", JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) return;

        String maHD = txtMaHD.getText().trim();
        if (hoaDonDAO.timKiemTheoMa(maHD) != null) {
            JOptionPane.showMessageDialog(this, "Mã HD đã tồn tại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        KhachHang kh = (KhachHang) cbKhachHang.getSelectedItem();
        NhanVien nv = (NhanVien) cbNhanVien.getSelectedItem();
        HoaDon hoaDon = new HoaDon(maHD, kh, nv);

        for (MucGioHang muc : gioHang.getDanhSachMuc()) {
            ChiTietHoaDon ct = new ChiTietHoaDon(
                muc.getSanPham(),
                muc.getSoLuong(),
                muc.getSanPham().getDonGia()
            );
            hoaDon.themChiTiet(ct);
        }

        String phuongThucTT = (String) cbPhuongThucTT.getSelectedItem();
        String maGG = maGiamGiaDangChon != null ? maGiamGiaDangChon.getMaCode() : "";
        double thanhTienCuoi = gioHang.getTongTien();
        if (maGiamGiaDangChon != null) {
            thanhTienCuoi -= maGiamGiaDangChon.tinhTienGiam(thanhTienCuoi);
            maGiamGiaDAO.suDungMaGiamGia(maGiamGiaDangChon.getMaCode());
        }

        hoaDonDAO.themHoaDon(hoaDon);

        String filePath = xuatFileDAO.taoDuongDanFileHoaDon(maHD);
        xuatFileDAO.xuatHoaDonRaFileTT(hoaDon, filePath, phuongThucTT, maGG, thanhTienCuoi);

        loadDanhSachHoaDon();

        gioHang.xoaTatCa();
        maGiamGiaDangChon = null;
        loadGioHang();
        txtTongTien.setText("0 VND");
        lblTienGiamGia.setText("0 VND");
        lblThanhTien.setText("0 VND");
        txtTienKhachDua.setText("");
        lblTienThua.setText("0 VND");
        txtMaGiamGia.setText("");
        txtMaHD.setText("HD" + System.currentTimeMillis() % 10000);

        JOptionPane.showMessageDialog(this,
            "✅✅✅ THANH TOÁN THÀNH CÔNG! ✅✅✅\n\n📄 File: " + filePath,
            "Thành công", JOptionPane.INFORMATION_MESSAGE);
    }

    private void xuatFileTXT() {
        if (hoaDonDAO.getDanhSachHoaDon().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Chưa có hóa đơn!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String filePath = xuatFileDAO.taoDuongDanFileLichSu();
        boolean thanhCong = xuatFileDAO.xuatLichSuHoaDon(
            hoaDonDAO.getDanhSachHoaDon(),
            filePath
        );

        if (thanhCong) {
            JOptionPane.showMessageDialog(this,
                "✅ Xuất thành công!\n\nFile: " + filePath,
                "Thành công", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "❌ Xuất thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadDanhSachHoaDon() {
        tableLichSuModel.setRowCount(0);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM HH:mm");

        for (HoaDon hd : hoaDonDAO.getDanhSachHoaDon()) {
            tableLichSuModel.addRow(new Object[]{
                hd.getMaHoaDon(),
                hd.getKhachHang().getTenKhachHang(),
                hd.getNhanVien().getTenNhanVien().substring(0, Math.min(10, hd.getNhanVien().getTenNhanVien().length())),
                sdf.format(hd.getNgayLap()),
                String.format("%,.0f", hd.getTongTien()),
                "Tiền mặt",
                "",
                String.format("%,.0f", hd.getTongTien())
            });
        }
    }

    private void lamMoi() {
        gioHang.xoaTatCa();
        maGiamGiaDangChon = null;
        loadGioHang();
        txtTongTien.setText("0 VND");
        lblTienGiamGia.setText("0 VND");
        lblThanhTien.setText("0 VND");
        txtTienKhachDua.setText("");
        lblTienThua.setText("0 VND");
        txtMaGiamGia.setText("");
        txtMaHD.setText("HD" + System.currentTimeMillis() % 10000);
        txtSoLuong.setText("1");

        loadDanhSachHoaDon();

        JOptionPane.showMessageDialog(this, "🔄 Đã làm mới!");
    }

    private void hienThiDanhSachMaGG() {
        StringBuilder sb = new StringBuilder();
        sb.append("🎟️ DANH SÁCH MÃ GIẢM GIÁ 🎟️\n\n");

        for (MaGiamGia ma : maGiamGiaDAO.getDanhSachMaGiamGia()) {
            String trangThai = ma.coTheSuDung() ? "✅ Có thể dùng" : "❌ Không thể dùng";
            sb.append(String.format("📌 Mã: %s\n", ma.getMaCode()));
            sb.append(String.format("   Tên: %s\n", ma.getTenCode()));
            sb.append(String.format("   Giảm: %d%%\n", ma.getPhanTramGiam()));
            sb.append(String.format("   %s\n", trangThai));
            sb.append("   " + "─".repeat(30) + "\n");
        }

        JTextArea textArea = new JTextArea(sb.toString());
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(450, 350));

        JOptionPane.showMessageDialog(this, scrollPane, "🎟️ Mã Giảm Giá", JOptionPane.INFORMATION_MESSAGE);
    }
}

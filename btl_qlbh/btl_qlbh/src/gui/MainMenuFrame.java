package gui;

import dao.*;
import javax.swing.*;
import java.awt.*;

/**
 * Giao diện chính - Menu chính
 */
public class MainMenuFrame extends JFrame {
    private TaiKhoanDAO taiKhoanDAO;
    private NhanVienDAO nhanVienDAO;
    private SanPhamDAO sanPhamDAO;
    private KhachHangDAO khachHangDAO;
    private HoaDonDAO hoaDonDAO;

    public MainMenuFrame(TaiKhoanDAO taiKhoanDAO) {
        this.taiKhoanDAO = taiKhoanDAO;
        this.nhanVienDAO = new NhanVienDAO();
        this.sanPhamDAO = new SanPhamDAO();
        this.khachHangDAO = new KhachHangDAO();
        this.hoaDonDAO = new HoaDonDAO();

        setTitle("Hệ thống quản lý bán hàng");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Tiêu đề
        JLabel lblTitle = new JLabel("HỆ THỐNG QUẢN LÝ BÁN HÀNG", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        mainPanel.add(lblTitle, BorderLayout.NORTH);

        // Menu panel
        JPanel menuPanel = new JPanel(new GridLayout(4, 2, 10, 10));

        JButton btnNhanVien = new JButton("Quản lý Nhân viên");
        btnNhanVien.setFont(new Font("Arial", Font.PLAIN, 14));
        btnNhanVien.addActionListener(e -> moNhanVienUI());
        menuPanel.add(btnNhanVien);

        JButton btnTaiKhoan = new JButton("Quản lý Tài khoản");
        btnTaiKhoan.setFont(new Font("Arial", Font.PLAIN, 14));
        btnTaiKhoan.addActionListener(e -> moTaiKhoanUI());
        menuPanel.add(btnTaiKhoan);

        JButton btnSanPham = new JButton("Quản lý Sản phẩm");
        btnSanPham.setFont(new Font("Arial", Font.PLAIN, 14));
        btnSanPham.addActionListener(e -> moSanPhamUI());
        menuPanel.add(btnSanPham);

        JButton btnKhachHang = new JButton("Quản lý Khách hàng");
        btnKhachHang.setFont(new Font("Arial", Font.PLAIN, 14));
        btnKhachHang.addActionListener(e -> moKhachHangUI());
        menuPanel.add(btnKhachHang);

        JButton btnHoaDon = new JButton("Quản lý Hóa đơn");
        btnHoaDon.setFont(new Font("Arial", Font.PLAIN, 14));
        btnHoaDon.addActionListener(e -> moHoaDonUI());
        menuPanel.add(btnHoaDon);

        JButton btnAbout = new JButton("About Me");
        btnAbout.setFont(new Font("Arial", Font.PLAIN, 14));
        btnAbout.addActionListener(e -> moAboutUI());
        menuPanel.add(btnAbout);

        JButton btnDangXuat = new JButton("Đăng xuất");
        btnDangXuat.setFont(new Font("Arial", Font.PLAIN, 14));
        btnDangXuat.addActionListener(e -> dangXuat());
        menuPanel.add(btnDangXuat);

        JButton btnThoat = new JButton("Thoát");
        btnThoat.setFont(new Font("Arial", Font.PLAIN, 14));
        btnThoat.addActionListener(e -> System.exit(0));
        menuPanel.add(btnThoat);

        mainPanel.add(menuPanel, BorderLayout.CENTER);

        add(mainPanel);
    }

    private void moNhanVienUI() {
        NhanVienFrame frame = new NhanVienFrame(nhanVienDAO);
        frame.setVisible(true);
    }

    private void moTaiKhoanUI() {
        TaiKhoanFrame frame = new TaiKhoanFrame(taiKhoanDAO);
        frame.setVisible(true);
    }

    private void moSanPhamUI() {
        SanPhamFrame frame = new SanPhamFrame(sanPhamDAO);
        frame.setVisible(true);
    }

    private void moKhachHangUI() {
        KhachHangFrame frame = new KhachHangFrame(khachHangDAO);
        frame.setVisible(true);
    }

    private void moHoaDonUI() {
        HoaDonFrame frame = new HoaDonFrame(hoaDonDAO, khachHangDAO, nhanVienDAO, sanPhamDAO);
        frame.setVisible(true);
    }

    private void moAboutUI() {
        AboutFrame frame = new AboutFrame();
        frame.setVisible(true);
    }

    private void dangXuat() {
        this.dispose();
        DangNhapFrame loginFrame = new DangNhapFrame(taiKhoanDAO);
        loginFrame.setVisible(true);
    }
}

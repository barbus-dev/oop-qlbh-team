package gui;

import dao.TaiKhoanDAO;
import javax.swing.*;
import java.awt.*;

/**
 * Giao diện đăng nhập
 */
public class DangNhapFrame extends JFrame {
    private TaiKhoanDAO taiKhoanDAO;
    private JTextField txtTenDangNhap;
    private JPasswordField txtMatKhau;

    public DangNhapFrame(TaiKhoanDAO taiKhoanDAO) {
        this.taiKhoanDAO = taiKhoanDAO;
        setTitle("Đăng nhập hệ thống");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Tiêu đề
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        JLabel lblTitle = new JLabel("ĐĂNG NHẬP HỆ THỐNG", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        mainPanel.add(lblTitle, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        mainPanel.add(new JLabel("Tên đăng nhập:"), gbc);

        gbc.gridx = 1;
        txtTenDangNhap = new JTextField(15);
        mainPanel.add(txtTenDangNhap, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        mainPanel.add(new JLabel("Mật khẩu:"), gbc);

        gbc.gridx = 1;
        txtMatKhau = new JPasswordField(15);
        mainPanel.add(txtMatKhau, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));

        JButton btnDangNhap = new JButton("Đăng nhập");
        btnDangNhap.addActionListener(e -> dangNhap());
        buttonPanel.add(btnDangNhap);

        JButton btnThoat = new JButton("Thoát");
        btnThoat.addActionListener(e -> System.exit(0));
        buttonPanel.add(btnThoat);

        mainPanel.add(buttonPanel, gbc);

        add(mainPanel);
    }

    private void dangNhap() {
        String tenDangNhap = txtTenDangNhap.getText().trim();
        String matKhau = new String(txtMatKhau.getPassword());

        if (tenDangNhap.isEmpty() || matKhau.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (taiKhoanDAO.kiemTraDangNhap(tenDangNhap, matKhau)) {
            this.dispose();
            MainMenuFrame mainMenu = new MainMenuFrame(taiKhoanDAO);
            mainMenu.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Tên đăng nhập hoặc mật khẩu không đúng!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
}

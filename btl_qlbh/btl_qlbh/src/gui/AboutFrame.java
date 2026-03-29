package gui;
import javax.swing.*;
import java.awt.*;

/**
 * Giao diện About Me
 */
public class AboutFrame extends JFrame {
    public AboutFrame() {
        setTitle("About Me");
        setSize(500, 400);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Tiêu đề
        JLabel lblTitle = new JLabel("THÔNG TIN SINH VIÊN", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        mainPanel.add(lblTitle, BorderLayout.NORTH);

        // Thông tin sinh viên
        String[] columnNames = {"Họ tên", "Mã SV", "Lớp"};

        Object[][] data = {
            {"Nguyễn Minh Hiếu", "24100388", "ICT4"},
            {"Dương Công Hiếu", "24100502", "ICT4"},
            {"Nguyễn Thành Nam", "24100292", "ICT1"}
        };

        JTable table = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(table);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(25);

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Panel dưới: Môn học + Giảng viên + Mô tả
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));

        JLabel lblSubject = new JLabel("Môn học: Lập trình hướng đối tượng");
        lblSubject.setFont(new Font("Arial", Font.BOLD, 14));
        lblSubject.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblTeacher = new JLabel("Giảng viên hướng dẫn: Phan Thị Hoài");
        lblTeacher.setFont(new Font("Arial", Font.BOLD, 14));
        lblTeacher.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Mô tả
        JTextArea txtMoTa = new JTextArea(5, 30);
        txtMoTa.setText("Đồ án này được thực hiện trong khuôn khổ môn Lập trình hướng đối tượng.\n" +
                "Hệ thống quản lý các chức năng: Quản lý nhân viên, tài khoản, sản phẩm, khách hàng và hóa đơn.\n" +
                "Sử dụng ngôn ngữ Java và thư viện Swing để xây dựng giao diện.");
        txtMoTa.setEditable(false);
        txtMoTa.setLineWrap(true);
        txtMoTa.setWrapStyleWord(true);
        txtMoTa.setFont(new Font("Arial", Font.ITALIC, 12));

        JPanel descPanel = new JPanel(new BorderLayout());
        descPanel.setBorder(BorderFactory.createTitledBorder("Mô tả"));
        descPanel.add(new JScrollPane(txtMoTa), BorderLayout.CENTER);
        descPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        bottomPanel.add(lblSubject);
        bottomPanel.add(Box.createVerticalStrut(5));
        bottomPanel.add(lblTeacher);
        bottomPanel.add(Box.createVerticalStrut(10));
        bottomPanel.add(descPanel);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }
}
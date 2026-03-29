import dao.TaiKhoanDAO;
import gui.DangNhapFrame;

/**
 * Lớp chính để chạy ứng dụng
 * Hệ thống quản lý bán hàng
 */
public class Main {
    public static void main(String[] args) {
        // Thiết lập Look and Feel
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            try {
                javax.swing.UIManager.setLookAndFeel(javax.swing.UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        // Khởi chạy ứng dụng trong EDT
        java.awt.EventQueue.invokeLater(() -> {
            TaiKhoanDAO taiKhoanDAO = new TaiKhoanDAO();
            DangNhapFrame loginFrame = new DangNhapFrame(taiKhoanDAO);
            loginFrame.setVisible(true);
        });
    }
}

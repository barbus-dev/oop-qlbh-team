package dao;

import model.HoaDon;
import model.ChiTietHoaDon;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

/**
 * Lớp DAO xử lý xuất file
 */
public class XuatFileDAO {
    private static final String FOLDER_LICH_SU = "lich_su_don_hang";
    private SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
    private SimpleDateFormat fileFormat = new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss");

    /**
     * Xuất một hóa đơn ra file TXT
     */
    public boolean xuatHoaDonRaFileTXT(HoaDon hoaDon, String filePath) {
        try {
            File file = new File(filePath);
            file.getParentFile().mkdirs(); // Tạo folder nếu chưa tồn tại

            try (PrintWriter writer = new PrintWriter(new FileWriter(file, true))) { // true = append mode
                writer.println("========================================");
                writer.println("HOA DON: " + hoaDon.getMaHoaDon());
                writer.println("Khach hang: " + hoaDon.getKhachHang().getTenKhachHang());
                writer.println("Nhan vien: " + hoaDon.getNhanVien().getTenNhanVien());
                writer.println("Ngay lap: " + dateFormat.format(hoaDon.getNgayLap()));
                writer.println("----------------------------------------");
                writer.println("Chi tiet:");

                int stt = 1;
                for (ChiTietHoaDon ct : hoaDon.getChiTietList()) {
                    writer.printf("%d. %s x%d - %,.0f VND%n",
                        stt++,
                        ct.getSanPham().getTenSanPham(),
                        ct.getSoLuong(),
                        ct.getThanhTien()
                    );
                }

                writer.println("----------------------------------------");
                writer.printf("TONG TIEN: %,.0f VND%n", hoaDon.getTongTien());
                writer.println("========================================");
                writer.println();
            }

            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Xuất lịch sử toàn bộ hóa đơn ra file TXT
     */
    public boolean xuatLichSuHoaDon(ArrayList<HoaDon> danhSachHoaDon, String filePath) {
        try {
            File file = new File(filePath);
            file.getParentFile().mkdirs();

            try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
                writer.println("========================================");
                writer.println("LICH SU DON HANG");
                writer.println("Ngay xuat: " + dateFormat.format(new Date()));
                writer.println("========================================");
                writer.println();

                if (danhSachHoaDon.isEmpty()) {
                    writer.println("Khong co hoa don nao!");
                    writer.println("========================================");
                    return true;
                }

                // Xuất từng hóa đơn
                for (HoaDon hd : danhSachHoaDon) {
                    writer.println("----------------------------------------");
                    writer.println("HOA DON: " + hd.getMaHoaDon());
                    writer.println("Khach hang: " + hd.getKhachHang().getTenKhachHang());
                    writer.println("Nhan vien: " + hd.getNhanVien().getTenNhanVien());
                    writer.println("Ngay lap: " + dateFormat.format(hd.getNgayLap()));
                    writer.println("----------------------------------------");
                    writer.println("Chi tiet:");

                    int stt = 1;
                    for (ChiTietHoaDon ct : hd.getChiTietList()) {
                        writer.printf("%d. %s x%d - %,.0f VND%n",
                            stt++,
                            ct.getSanPham().getTenSanPham(),
                            ct.getSoLuong(),
                            ct.getThanhTien()
                        );
                    }

                    writer.println("----------------------------------------");
                    writer.printf("TONG TIEN: %,.0f VND%n", hd.getTongTien());
                    writer.println("========================================");
                    writer.println();
                }

                // Tổng kết
                writer.println("========================================");
                writer.printf("TONG SO HOA DON: %d%n", danhSachHoaDon.size());

                double tongDoanhThu = 0;
                for (HoaDon hd : danhSachHoaDon) {
                    tongDoanhThu += hd.getTongTien();
                }
                writer.printf("TONG DOANH THU: %,.0f VND%n", tongDoanhThu);
                writer.println("========================================");

                return true;
            }
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Tạo đường dẫn file mặc định cho lịch sử
     */
    public String taoDuongDanFileLichSu() {
        Date now = new Date();
        String fileName = "lich_su_" + fileFormat.format(now) + ".txt";
        return FOLDER_LICH_SU + File.separator + fileName;
    }

    /**
     * Tạo đường dẫn file cho một hóa đơn cụ thể
     */
    public String taoDuongDanFileHoaDon(String maHoaDon) {
        Date now = new Date();
        String fileName = maHoaDon + "_" + fileFormat.format(now) + ".txt";
        return FOLDER_LICH_SU + File.separator + fileName;
    }

    /**
     * Xuất hóa đơn ra file TXT với thông tin thanh toán
     */
    public boolean xuatHoaDonRaFileTT(HoaDon hoaDon, String filePath,
                                       String phuongThucTT, String maGG, double thanhTienCuoi) {
        try {
            File file = new File(filePath);
            file.getParentFile().mkdirs();

            try (PrintWriter writer = new PrintWriter(new FileWriter(file, true))) {
                writer.println("========================================");
                writer.println("💳 HOA DON BAN HANG");
                writer.println("========================================");
                writer.println("Ma hoa don: " + hoaDon.getMaHoaDon());
                writer.println("Khach hang: " + hoaDon.getKhachHang().getTenKhachHang());
                writer.println("Nhan vien: " + hoaDon.getNhanVien().getTenNhanVien());
                writer.println("Ngay lap: " + dateFormat.format(hoaDon.getNgayLap()));
                writer.println("----------------------------------------");
                writer.println("CHI TIET SAN PHAM:");

                int stt = 1;
                for (ChiTietHoaDon ct : hoaDon.getChiTietList()) {
                    writer.printf("%d. %s x%d - %,.0f VND%n",
                        stt++,
                        ct.getSanPham().getTenSanPham(),
                        ct.getSoLuong(),
                        ct.getThanhTien()
                    );
                }

                writer.println("----------------------------------------");
                writer.printf("TONG TIEN: %,.0f VND%n", hoaDon.getTongTien());

                if (!maGG.isEmpty()) {
                    writer.println("Ma giam gia: " + maGG);
                    double tienGiam = hoaDon.getTongTien() - thanhTienCuoi;
                    writer.printf("TIEN GIAM: %,.0f VND%n", tienGiam);
                }

                writer.println("----------------------------------------");
                writer.println("THANH TOAN:");
                writer.println("Phuong thuc: " + phuongThucTT);
                writer.printf("THANH TIEN: %,.0f VND%n", thanhTienCuoi);
                writer.println("========================================");
                writer.println();
            }

            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
}

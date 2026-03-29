package dao;

import model.SanPham;
import java.util.ArrayList;

/**
 * Lớp DAO quản lý danh sách sản phẩm
 */
public class SanPhamDAO {
    private ArrayList<SanPham> danhSachSanPham;

    public SanPhamDAO() {
        danhSachSanPham = new ArrayList<>();
        // Dữ liệu mẫu
        themSanPham(new SanPham("SP001", "Laptop Dell", 15000000, 10));
        themSanPham(new SanPham("SP002", "Mouse Logitech", 250000, 50));
        themSanPham(new SanPham("SP003", "Bàn phím cơ", 800000, 30));
        themSanPham(new SanPham("SP004", "Màn hình Samsung", 3500000, 15));
    }

    public void themSanPham(SanPham sanPham) {
        danhSachSanPham.add(sanPham);
    }

    public void suaSanPham(int index, SanPham sanPham) {
        if (index >= 0 && index < danhSachSanPham.size()) {
            danhSachSanPham.set(index, sanPham);
        }
    }

    public void xoaSanPham(int index) {
        if (index >= 0 && index < danhSachSanPham.size()) {
            danhSachSanPham.remove(index);
        }
    }

    public ArrayList<SanPham> getDanhSachSanPham() {
        return danhSachSanPham;
    }

    public SanPham timKiemTheoMa(String maSanPham) {
        for (SanPham sp : danhSachSanPham) {
            if (sp.getMaSanPham().equalsIgnoreCase(maSanPham)) {
                return sp;
            }
        }
        return null;
    }

    public ArrayList<SanPham> timKiemTheoTen(String tenSanPham) {
        ArrayList<SanPham> ketQua = new ArrayList<>();
        for (SanPham sp : danhSachSanPham) {
            if (sp.getTenSanPham().toLowerCase().contains(tenSanPham.toLowerCase())) {
                ketQua.add(sp);
            }
        }
        return ketQua;
    }
}

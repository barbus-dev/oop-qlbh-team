package model;

import java.util.ArrayList;

/**
 * Lớp quản lý giỏ hàng tạm thời
 */
public class GioHang {
    private ArrayList<MucGioHang> danhSachMuc;

    public GioHang() {
        this.danhSachMuc = new ArrayList<>();
    }

    /**
     * Thêm sản phẩm vào giỏ hàng
     * Nếu sản phẩm đã tồn tại, tăng số lượng
     */
    public void themSanPham(SanPham sanPham, int soLuong) {
        // Kiểm tra xem sản phẩm đã có trong giỏ chưa
        for (MucGioHang muc : danhSachMuc) {
            if (muc.getSanPham().getMaSanPham().equals(sanPham.getMaSanPham())) {
                // Sản phẩm đã có, tăng số lượng
                muc.setSoLuong(muc.getSoLuong() + soLuong);
                return;
            }
        }

        // Sản phẩm chưa có, thêm mới
        danhSachMuc.add(new MucGioHang(sanPham, soLuong));
    }

    /**
     * Xóa sản phẩm khỏi giỏ hàng theo index
     */
    public void xoaSanPham(int index) {
        if (index >= 0 && index < danhSachMuc.size()) {
            danhSachMuc.remove(index);
        }
    }

    /**
     * Cập nhật số lượng sản phẩm
     */
    public void capNhatSoLuong(int index, int soLuongMoi) {
        if (index >= 0 && index < danhSachMuc.size()) {
            MucGioHang muc = danhSachMuc.get(index);
            muc.setSoLuong(soLuongMoi);
        }
    }

    /**
     * Xóa toàn bộ giỏ hàng
     */
    public void xoaTatCa() {
        danhSachMuc.clear();
    }

    /**
     * Lấy danh sách các mục trong giỏ
     */
    public ArrayList<MucGioHang> getDanhSachMuc() {
        return danhSachMuc;
    }

    /**
     * Tính tổng tiền của giỏ hàng
     */
    public double getTongTien() {
        double tong = 0;
        for (MucGioHang muc : danhSachMuc) {
            tong += muc.getThanhTien();
        }
        return tong;
    }

    /**
     * Lấy số lượng mục trong giỏ
     */
    public int getSoLuongMuc() {
        return danhSachMuc.size();
    }

    /**
     * Kiểm tra giỏ hàng có trống không
     */
    public boolean laTrong() {
        return danhSachMuc.isEmpty();
    }
}

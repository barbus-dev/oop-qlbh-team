package model;

/**
 * Lớp đại diện cho một mục trong giỏ hàng
 */
public class MucGioHang {
    private SanPham sanPham;
    private int soLuong;
    private double thanhTien;

    public MucGioHang(SanPham sanPham, int soLuong) {
        this.sanPham = sanPham;
        this.soLuong = soLuong;
        this.thanhTien = soLuong * sanPham.getDonGia();
    }

    // Getters
    public SanPham getSanPham() {
        return sanPham;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public double getThanhTien() {
        return thanhTien;
    }

    // Setters
    public void setSanPham(SanPham sanPham) {
        this.sanPham = sanPham;
        capNhatThanhTien();
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
        capNhatThanhTien();
    }

    // Auto-calculate thành tiền
    private void capNhatThanhTien() {
        this.thanhTien = this.soLuong * this.sanPham.getDonGia();
    }

    @Override
    public String toString() {
        return sanPham.getTenSanPham() + " x" + soLuong + " = " + String.format("%,.0f", thanhTien) + " VND";
    }
}

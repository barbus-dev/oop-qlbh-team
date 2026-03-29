package model;

/**
 * Lớp đại diện cho chi tiết hóa đơn
 */
public class ChiTietHoaDon {
    private SanPham sanPham;
    private int soLuong;
    private double donGia;
    private double thanhTien;

    public ChiTietHoaDon(SanPham sanPham, int soLuong, double donGia) {
        this.sanPham = sanPham;
        this.soLuong = soLuong;
        this.donGia = donGia;
        this.thanhTien = soLuong * donGia;
    }

    // Getters
    public SanPham getSanPham() {
        return sanPham;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public double getDonGia() {
        return donGia;
    }

    public double getThanhTien() {
        return thanhTien;
    }

    // Setters
    public void setSanPham(SanPham sanPham) {
        this.sanPham = sanPham;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
        this.thanhTien = soLuong * donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
        this.thanhTien = soLuong * donGia;
    }

    @Override
    public String toString() {
        return sanPham.getTenSanPham() + " x" + soLuong + " - " + thanhTien + " VND";
    }
}

package model;

import java.util.ArrayList;
import java.util.Date;

/**
 * Lớp đại diện cho hóa đơn
 */
public class HoaDon {
    private String maHoaDon;
    private KhachHang khachHang;
    private NhanVien nhanVien;
    private Date ngayLap;
    private ArrayList<ChiTietHoaDon> chiTietList;
    private double tongTien;

    public HoaDon(String maHoaDon, KhachHang khachHang, NhanVien nhanVien) {
        this.maHoaDon = maHoaDon;
        this.khachHang = khachHang;
        this.nhanVien = nhanVien;
        this.ngayLap = new Date();
        this.chiTietList = new ArrayList<>();
        this.tongTien = 0;
    }

    // Getters
    public String getMaHoaDon() {
        return maHoaDon;
    }

    public KhachHang getKhachHang() {
        return khachHang;
    }

    public NhanVien getNhanVien() {
        return nhanVien;
    }

    public Date getNgayLap() {
        return ngayLap;
    }

    public ArrayList<ChiTietHoaDon> getChiTietList() {
        return chiTietList;
    }

    public double getTongTien() {
        return tongTien;
    }

    // Setters
    public void setMaHoaDon(String maHoaDon) {
        this.maHoaDon = maHoaDon;
    }

    public void setKhachHang(KhachHang khachHang) {
        this.khachHang = khachHang;
    }

    public void setNhanVien(NhanVien nhanVien) {
        this.nhanVien = nhanVien;
    }

    public void setNgayLap(Date ngayLap) {
        this.ngayLap = ngayLap;
    }

    // Methods
    public void themChiTiet(ChiTietHoaDon chiTiet) {
        chiTietList.add(chiTiet);
        tongTien += chiTiet.getThanhTien();
    }

    public void xoaChiTiet(int index) {
        if (index >= 0 && index < chiTietList.size()) {
            tongTien -= chiTietList.get(index).getThanhTien();
            chiTietList.remove(index);
        }
    }

    @Override
    public String toString() {
        return maHoaDon + " - " + khachHang.getTenKhachHang() + " - " + tongTien + " VND";
    }
}

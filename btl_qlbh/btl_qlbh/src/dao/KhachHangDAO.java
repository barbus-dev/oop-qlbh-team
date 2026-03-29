package dao;

import model.KhachHang;
import java.util.ArrayList;

/**
 * Lớp DAO quản lý danh sách khách hàng
 */
public class KhachHangDAO {
    private ArrayList<KhachHang> danhSachKhachHang;

    public KhachHangDAO() {
        danhSachKhachHang = new ArrayList<>();
        // Dữ liệu mẫu
        themKhachHang(new KhachHang("KH001", "Phạm Văn D", "0934567890", "Hà Nội"));
        themKhachHang(new KhachHang("KH002", "Hoàng Thị E", "0945678901", "HCM"));
    }

    public void themKhachHang(KhachHang khachHang) {
        danhSachKhachHang.add(khachHang);
    }

    public void suaKhachHang(int index, KhachHang khachHang) {
        if (index >= 0 && index < danhSachKhachHang.size()) {
            danhSachKhachHang.set(index, khachHang);
        }
    }

    public void xoaKhachHang(int index) {
        if (index >= 0 && index < danhSachKhachHang.size()) {
            danhSachKhachHang.remove(index);
        }
    }

    public ArrayList<KhachHang> getDanhSachKhachHang() {
        return danhSachKhachHang;
    }

    public KhachHang timKiemTheoMa(String maKhachHang) {
        for (KhachHang kh : danhSachKhachHang) {
            if (kh.getMaKhachHang().equalsIgnoreCase(maKhachHang)) {
                return kh;
            }
        }
        return null;
    }
}

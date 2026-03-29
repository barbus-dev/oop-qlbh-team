package dao;

import model.HoaDon;
import java.util.ArrayList;

/**
 * Lớp DAO quản lý danh sách hóa đơn
 */
public class HoaDonDAO {
    private ArrayList<HoaDon> danhSachHoaDon;

    public HoaDonDAO() {
        danhSachHoaDon = new ArrayList<>();
    }

    public void themHoaDon(HoaDon hoaDon) {
        danhSachHoaDon.add(hoaDon);
    }

    public void xoaHoaDon(int index) {
        if (index >= 0 && index < danhSachHoaDon.size()) {
            danhSachHoaDon.remove(index);
        }
    }

    public ArrayList<HoaDon> getDanhSachHoaDon() {
        return danhSachHoaDon;
    }

    public HoaDon timKiemTheoMa(String maHoaDon) {
        for (HoaDon hd : danhSachHoaDon) {
            if (hd.getMaHoaDon().equalsIgnoreCase(maHoaDon)) {
                return hd;
            }
        }
        return null;
    }
}

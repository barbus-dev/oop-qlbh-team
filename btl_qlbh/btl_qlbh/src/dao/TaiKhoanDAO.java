package dao;

import model.TaiKhoan;
import java.util.ArrayList;

/**
 * Lớp DAO quản lý danh sách tài khoản
 */
public class TaiKhoanDAO {
    private ArrayList<TaiKhoan> danhSachTaiKhoan;

    public TaiKhoanDAO() {
        danhSachTaiKhoan = new ArrayList<>();
        // Thêm tài khoản mặc định
        themTaiKhoan(new TaiKhoan("admin", "admin123", "Admin"));
        themTaiKhoan(new TaiKhoan("nhanvien", "123456", "Nhân viên"));
    }

    public void themTaiKhoan(TaiKhoan taiKhoan) {
        danhSachTaiKhoan.add(taiKhoan);
    }

    public void suaTaiKhoan(int index, TaiKhoan taiKhoan) {
        if (index >= 0 && index < danhSachTaiKhoan.size()) {
            danhSachTaiKhoan.set(index, taiKhoan);
        }
    }

    public void xoaTaiKhoan(int index) {
        if (index >= 0 && index < danhSachTaiKhoan.size()) {
            danhSachTaiKhoan.remove(index);
        }
    }

    public ArrayList<TaiKhoan> getDanhSachTaiKhoan() {
        return danhSachTaiKhoan;
    }

    public TaiKhoan timKiem(String tenDangNhap) {
        for (TaiKhoan tk : danhSachTaiKhoan) {
            if (tk.getTenDangNhap().equalsIgnoreCase(tenDangNhap)) {
                return tk;
            }
        }
        return null;
    }

    public boolean kiemTraDangNhap(String tenDangNhap, String matKhau) {
        TaiKhoan tk = timKiem(tenDangNhap);
        return tk != null && tk.getMatKhau().equals(matKhau);
    }
}

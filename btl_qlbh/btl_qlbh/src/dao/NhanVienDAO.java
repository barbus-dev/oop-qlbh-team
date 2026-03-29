package dao;

import model.NhanVien;
import java.util.ArrayList;

/**
 * Lớp DAO quản lý danh sách nhân viên
 */
public class NhanVienDAO {
    private ArrayList<NhanVien> danhSachNhanVien;

    public NhanVienDAO() {
        danhSachNhanVien = new ArrayList<>();
        // Dữ liệu mẫu
        themNhanVien(new NhanVien("NV001", "Nguyễn Văn A", "0901234567", "Quản lý"));
        themNhanVien(new NhanVien("NV002", "Trần Thị B", "0912345678", "Nhân viên bán hàng"));
        themNhanVien(new NhanVien("NV003", "Lê Văn C", "0923456789", "Thủ kho"));
    }

    public void themNhanVien(NhanVien nhanVien) {
        danhSachNhanVien.add(nhanVien);
    }

    public void suaNhanVien(int index, NhanVien nhanVien) {
        if (index >= 0 && index < danhSachNhanVien.size()) {
            danhSachNhanVien.set(index, nhanVien);
        }
    }

    public void xoaNhanVien(int index) {
        if (index >= 0 && index < danhSachNhanVien.size()) {
            danhSachNhanVien.remove(index);
        }
    }

    public ArrayList<NhanVien> getDanhSachNhanVien() {
        return danhSachNhanVien;
    }

    public NhanVien timKiemTheoMa(String maNhanVien) {
        for (NhanVien nv : danhSachNhanVien) {
            if (nv.getMaNhanVien().equalsIgnoreCase(maNhanVien)) {
                return nv;
            }
        }
        return null;
    }

    public ArrayList<NhanVien> timKiemTheoTen(String tenNhanVien) {
        ArrayList<NhanVien> ketQua = new ArrayList<>();
        for (NhanVien nv : danhSachNhanVien) {
            if (nv.getTenNhanVien().toLowerCase().contains(tenNhanVien.toLowerCase())) {
                ketQua.add(nv);
            }
        }
        return ketQua;
    }
}

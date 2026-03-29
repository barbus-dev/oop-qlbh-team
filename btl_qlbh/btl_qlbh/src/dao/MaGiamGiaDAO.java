package dao;

import model.MaGiamGia;
import java.util.ArrayList;

/**
 * DAO quản lý mã giảm giá
 */
public class MaGiamGiaDAO {
    private ArrayList<MaGiamGia> danhSachMaGiamGia;

    public MaGiamGiaDAO() {
        danhSachMaGiamGia = new ArrayList<>();
        // Thêm một số mã giảm giá mẫu
        themMaGiamGia(new MaGiamGia("SALE10", "Giảm 10%", 10));
        themMaGiamGia(new MaGiamGia("SALE20", "Giảm 20%", 20));
        themMaGiamGia(new MaGiamGia("SALE50", "Giảm 50%", 50));
        themMaGiamGia(new MaGiamGia("VIP30", "VIP giảm 30%", 30));
    }

    public void themMaGiamGia(MaGiamGia maGiamGia) {
        danhSachMaGiamGia.add(maGiamGia);
    }

    public ArrayList<MaGiamGia> getDanhSachMaGiamGia() {
        return danhSachMaGiamGia;
    }

    /**
     * Tìm mã giảm giá theo code
     */
    public MaGiamGia timKiemTheoCode(String code) {
        for (MaGiamGia ma : danhSachMaGiamGia) {
            if (ma.getMaCode().equalsIgnoreCase(code)) {
                return ma;
            }
        }
        return null;
    }

    /**
     * Áp dụng mã giảm giá (đánh dấu đã sử dụng)
     */
    public void suDungMaGiamGia(String code) {
        MaGiamGia ma = timKiemTheoCode(code);
        if (ma != null) {
            ma.setDaSuDung(true);
        }
    }
}

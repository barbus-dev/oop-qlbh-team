package model;

/**
 * Lớp đại diện cho mã giảm giá
 */
public class MaGiamGia {
    private String maCode;
    private String tenCode;
    private int phanTramGiam; // % giảm giá (0-100)
    private boolean daSuDung; // Đã sử dụng chưa
    private boolean hoatDong; // Có hoạt động không

    public MaGiamGia(String maCode, String tenCode, int phanTramGiam) {
        this.maCode = maCode;
        this.tenCode = tenCode;
        this.phanTramGiam = phanTramGiam;
        this.daSuDung = false;
        this.hoatDong = true;
    }

    // Getters
    public String getMaCode() {
        return maCode;
    }

    public String getTenCode() {
        return tenCode;
    }

    public int getPhanTramGiam() {
        return phanTramGiam;
    }

    public boolean isDaSuDung() {
        return daSuDung;
    }

    public boolean isHoatDong() {
        return hoatDong;
    }

    // Setters
    public void setMaCode(String maCode) {
        this.maCode = maCode;
    }

    public void setTenCode(String tenCode) {
        this.tenCode = tenCode;
    }

    public void setPhanTramGiam(int phanTramGiam) {
        this.phanTramGiam = phanTramGiam;
    }

    public void setDaSuDung(boolean daSuDung) {
        this.daSuDung = daSuDung;
    }

    public void setHoatDong(boolean hoatDong) {
        this.hoatDong = hoatDong;
    }

    /**
     * Kiểm tra mã có thể sử dụng không
     */
    public boolean coTheSuDung() {
        return hoatDong && !daSuDung;
    }

    /**
     * Tính số tiền giảm giá
     */
    public double tinhTienGiam(double tongTien) {
        return tongTien * phanTramGiam / 100.0;
    }

    @Override
    public String toString() {
        return maCode + " - " + tenCode + " (Giảm " + phanTramGiam + "%)";
    }
}

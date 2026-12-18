package chuong2;

public final class bai10 {

    private String tenSp;
    private double donGia;
    private double giamGia;

    public bai10() {
    }

    public bai10(String tenSp, double donGia, double giamGia) {
        setTenSp(tenSp);
        setDonGia(donGia);
        setGiamGia(giamGia);
    }

    public String getTenSp() {
        return this.tenSp;
    }

    public void setTenSp(String tenSp) {
        if (tenSp == null || tenSp.trim().isEmpty()) {
            System.out.println("Ten san pham khong duoc de trong!");
            return;
        }
        this.tenSp = tenSp.trim();
    }

    public double getDonGia() {
        return this.donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia < 0) {
            System.out.println("Don gia khong duoc am!");
            return;
        }
        this.donGia = donGia;
    }

    public double getGiamGia() {
        return this.giamGia;
    }

    public void setGiamGia(double giamGia) {
        if (giamGia < 0) {
            System.out.println("Giam gia khong duoc am!");
            return;
        }
        this.giamGia = giamGia;
    }

    public double getGiaSauGiam() {
        double giaThuc = this.donGia - this.giamGia;
        return Math.max(0, giaThuc);
    }

    public void xuatThongTin() {
        System.out.println("Ten SP: " + tenSp
                + "  Don gia: " + donGia
                + "  Giam gia: " + giamGia
                + "  Gia sau giam: " + getGiaSauGiam());
    }

    public static void main(String[] args) {
        bai10 sp = new bai10();
        sp.setTenSp("Ban Phim Co");
        sp.setDonGia(1200000);
        sp.setGiamGia(150000);
        sp.setDonGia(-50000);

        System.out.println("Doc ten qua getter: " + sp.getTenSp());
        sp.xuatThongTin();
    }
}

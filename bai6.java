package chuong2;

public class bai6 {

    private String sanPham;
    private double gia;
    private double giamGia;
    private double Thue;

    bai6() {
        this.sanPham = "San pham 1";
        this.gia = 1000000;
        this.giamGia = 0.2;
        this.Thue = 0.1 * gia;
    }

    public bai6(String sanPham, double gia, double giamGia, double Thue) {
        this.sanPham = sanPham;
        this.gia = gia;
        this.giamGia = giamGia;
        this.Thue = Thue;
    }

    public String getSanPham() {
        return sanPham;
    }

    public void setSanPham(String sanPham) {
        this.sanPham = sanPham;
    }

    public double getGia() {
        return gia;
    }

    public void setGia(double gia) {
        this.gia = gia;
    }

    public double getGiamGia() {
        return giamGia;
    }

    public void setGiamGia(double giamGia) {
        this.giamGia = giamGia;
    }

    public double getThue() {
        return Thue;
    }

    public void setThue(double Thue) {
        this.Thue = Thue;
    }

    public double tinhGiaBan() {
        return gia * (1 - giamGia) * (1 + Thue);
    }

    public static void main(String[] args) {
        bai6 sp1 = new bai6();
        System.out.println("San pham: " + sp1.getSanPham());
        System.out.println("Gia: " + sp1.getGia());
        System.out.println("Giam gia: " + sp1.getGiamGia());
        System.out.println("Thue: " + sp1.getThue());
        System.out.println("Gia ban: " + sp1.tinhGiaBan());
    }
}

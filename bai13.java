package chuong2;

import java.util.Scanner;
public final class bai13 {
    private double chieuDai;
    private double chieuRong;
    public bai13() {
    }

    public bai13(double chieuDai, double chieuRong) {
        setChieuDai(chieuDai);
        setChieuRong(chieuRong);
    }

    public double getChieuDai() {
        return chieuDai;
    }

    public double getChieuRong() {
        return chieuRong;
    }

    public void setChieuDai(double chieuDai) {
        this.chieuDai = chieuDai;
    }

    public void setChieuRong(double chieuRong) {
        this.chieuRong = chieuRong;
    }

    public double tinhDienTich() {
        return chieuDai * chieuRong;
    
    }

    public double tinhChuVi() {
        return 2 * (chieuDai + chieuRong);
    }

    public void xuatThongTin() {
        System.out.println("Chieu dai: " + chieuDai
                + "  Chieu rong: " + chieuRong
                + "  Dien tich: " + tinhDienTich()
                + "  Chu vi: " + tinhChuVi());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap chieu dai: ");
        double chieuDai = Double.parseDouble(sc.nextLine());
        System.out.print("Nhap chieu rong: ");
        double chieuRong = Double.parseDouble(sc.nextLine());

        bai13 hinhChuNhat = new bai13(chieuDai, chieuRong);
        hinhChuNhat.xuatThongTin();
    }

}

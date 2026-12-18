package chuong2;

import java.util.Scanner;

public final class bai12 {
        private String maSanPham;
    private String tenSanPham;
    private double donGia;
    private int soLuongTonKho;

    public bai12() {
    }

    public bai12(String maSanPham, String tenSanPham, double donGia, int soLuongTonKho) {
        setMaSanPham(maSanPham);
        setTenSanPham(tenSanPham);
        setDonGia(donGia);
        setSoLuongTonKho(soLuongTonKho);
    }

    public String getMaSanPham() {
        return maSanPham;
    }

    public void setMaSanPham(String maSanPham) {
        this.maSanPham = maSanPham;
    }

    public String getTenSanPham() {
        return tenSanPham;
    }

    public void setTenSanPham(String tenSanPham) {
        this.tenSanPham = tenSanPham;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia > 0) {
            this.donGia = donGia;
        } else {
            System.out.println("Loi: Don gia phai lon hon 0!");
        }
    }

    public int getSoLuongTonKho() {
        return soLuongTonKho;
    }

    public void setSoLuongTonKho(int soLuongTonKho) {
        if (soLuongTonKho >= 0) {
            this.soLuongTonKho = soLuongTonKho;
        } else {
            System.out.println("Loi: So luong ton kho khong duoc nho hon 0!");
        }
    }

    public double tinhTongGiaTriTonKho() {
        return donGia * soLuongTonKho;
    }

    public void banHang(int soLuongBan) {
        if (soLuongBan <= 0) {
            System.out.println("Loi: So luong ban phai lon hon 0!");
        } else if (soLuongBan <= soLuongTonKho) {
            soLuongTonKho -= soLuongBan;
            System.out.println("Ban thanh cong " + soLuongBan + " san pham. Ton kho con lai: " + soLuongTonKho);
        } else {
            System.out.println("Het hang! Khong du so luong ton kho (chi con " + soLuongTonKho + ").");
        }
    }

    public void hienThiThongTin() {
        System.out.println("Ma san pham: " + maSanPham
                + "  Ten san pham: " + tenSanPham
                + "  Don gia: " + donGia
                + "  So luong ton kho: " + soLuongTonKho
                + "  Tong gia tri ton kho: " + tinhTongGiaTriTonKho());
    }
    void nhap () {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ma san pham: ");
        maSanPham = sc.nextLine();
        System.out.print("Nhap ten san pham: ");
        tenSanPham = sc.nextLine();
        System.out.print("Nhap don gia: ");
        donGia = Double.parseDouble(sc.nextLine());
        System.out.print("Nhap so luong ton kho: ");
        soLuongTonKho = Integer.parseInt(sc.nextLine());
    }

    public static void main(String[] args) {
        bai12 sp1 = new bai12();
        sp1.nhap();
        sp1.hienThiThongTin();
        sp1.banHang(5);
        sp1.hienThiThongTin();
        sp1.banHang(8);
        sp1.hienThiThongTin();
    }

}

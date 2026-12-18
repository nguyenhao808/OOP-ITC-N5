package chuong2;

import java.util.Scanner;

public class bai9 {

    public static class SanPham {
        private String tenSp;
        private double donGia;
        private double giamGia;

        public SanPham(String tenSp, double donGia) {
            this(tenSp, donGia, 0.0);
        }

        public SanPham(String tenSp, double donGia, double giamGia) {
            this.tenSp = tenSp;
            this.donGia = donGia;
            this.giamGia = giamGia;
        }

        private double getThueThuNhap() {
            return this.donGia * 0.1;
        }

        public void xuat() {
            System.out.println("Ten san pham: " + this.tenSp);
            System.out.printf("Don gia: %.2f%n", this.donGia);
            System.out.printf("Giam gia: %.2f%n", this.giamGia);
            System.out.printf("Thue thu nhap: %.2f%n", this.getThueThuNhap());
        }
    }

    public static void nhapSpKhongGiamGia(Scanner sc, SanPham[] spOut) {
        System.out.print("Nhap ten san pham 1 (khong giam gia): ");
        String tenSp = sc.nextLine();
        System.out.print("Nhap don gia san pham 1: ");
        double donGia = Double.parseDouble(sc.nextLine());

        spOut[0] = new SanPham(tenSp, donGia);
    }

    public static void nhapSpCoGiamGia(Scanner sc, SanPham[] spOut) {
        System.out.print("Nhap ten san pham 2 (co giam gia): ");
        String tenSp = sc.nextLine();
        System.out.print("Nhap don gia san pham 2: ");
        double donGia = Double.parseDouble(sc.nextLine());
        System.out.print("Nhap giam gia san pham 2: ");
        double giamGia = Double.parseDouble(sc.nextLine());

        spOut[0] = new SanPham(tenSp, donGia);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        SanPham[] sp1Holder = new SanPham[1];
        SanPham[] sp2Holder = new SanPham[1];

        nhapSpKhongGiamGia(sc, sp1Holder);
        nhapSpCoGiamGia(sc, sp2Holder);

        SanPham sp1 = sp1Holder[0];
        SanPham sp2 = sp2Holder[0];

        System.out.println("\n Thong tin san pham 1 ");
        sp1.xuat();

        System.out.println("\n Thong tin san pham 2 ");
        sp2.xuat();

        sc.close();
    }
}
package chuong2;

import java.util.Scanner;

public class bai8 {

    private String Sp1;
    private double Sp2;

    public bai8(String Sp1, double Sp2) {
        this.Sp1 = Sp1;
        this.Sp2 = Sp2;

    }

    public String getSp1() {
        return Sp1;
    }

    public void setSp1(String Sp1) {
        this.Sp1 = Sp1;
    }

    public double getSp2() {
        return Sp2;
    }

    public void setSp2(double Sp2) {
        this.Sp2 = Sp2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ten san pham 1: ");
        String Sp1 = sc.nextLine();
        System.out.print("Nhap ten san pham 2: ");
        String Sp2 = sc.nextLine();
        bai8 Sp = new bai8(Sp1, Double.parseDouble(Sp2));
        System.out.println("San pham 1: " + Sp.getSp1());
        System.out.println("San pham 2: " + Sp.getSp2());

    }
}

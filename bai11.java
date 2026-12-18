package chuong2;

public final class bai11 {
    private String maSinhVien;
    private String hoTen;
    private int tuoi;
    private double diemTrungBinh;

    public bai11() {
    }

    public bai11(String maSinhVien, String hoTen, int tuoi, double diemTrungBinh) {
        setMaSinhVien(maSinhVien);
        setHoTen(hoTen);
        setTuoi(tuoi);
        setDiemTrungBinh(diemTrungBinh);
    }

    public String getMaSinhVien() {
        return maSinhVien;
    }

    public void setMaSinhVien(String maSinhVien) {
        this.maSinhVien = maSinhVien;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        if (tuoi >= 18 && tuoi <= 100) {
            this.tuoi = tuoi;
        } else {
            System.out.println("Loi: Tuoi phai nam trong khoang tu 18 den 100!");
        }
    }

    public double getDiemTrungBinh() {
        return diemTrungBinh;
    }

    public void setDiemTrungBinh(double diemTrungBinh) {
        if (diemTrungBinh >= 0.0 && diemTrungBinh <= 10.0) {
            this.diemTrungBinh = diemTrungBinh;
        } else {
            System.out.println("Loi: Diem trung binh phai nam trong khoang tu 0.0 den 10.0!");
        }
    }

    public String xepLoaiHocLuc() {
        if (diemTrungBinh >= 8.0) {
            return "Gioi";
        } else if (diemTrungBinh >= 6.5) {
            return "Kha";
        } else if (diemTrungBinh >= 5.0) {
            return "Trung binh";
        } else {
            return "Yeu";
        }
    }

    public void hienThiThongTin() {
        System.out.println("Ma SV: " + maSinhVien
                + "  Ho ten: " + hoTen
                + "  Tuoi: " + tuoi
                + "  Diem TB: " + diemTrungBinh
                + "  Xep loai: " + xepLoaiHocLuc());
    }

    public static void main(String[] args) {
        bai11 sv1 = new bai11("SV001", "Cao Minh Hieu", 18, 8.5);
        sv1.hienThiThongTin();
    }
}

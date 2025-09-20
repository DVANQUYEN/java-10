package Class;

import java.util.Scanner;

public class KhachHang {
    private String hoTen241;
    private String soNha241;
    private String maCongTo241;

    public KhachHang() {}

    public KhachHang(String hoTen241, String soNha241, String maCongTo241) {
        this.hoTen241 = hoTen241;
        this.soNha241 = soNha241;
        this.maCongTo241 = maCongTo241;
    }

    public void nhap241(Scanner sc) {
        System.out.print("Nhap ho ten chu ho: ");
        hoTen241 = sc.nextLine();
        System.out.print("Nhap so nha: ");
        soNha241 = sc.nextLine();
        System.out.print("Nhap ma cong to: ");
        maCongTo241 = sc.nextLine();
    }

    public void hienThi241() {
        System.out.println("Ho ten chu ho: " + hoTen241);
        System.out.println("So nha: " + soNha241);
        System.out.println("Ma cong to: " + maCongTo241);
    }
}

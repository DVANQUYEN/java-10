package Class;

import java.util.Scanner;

public class BienLai {
    private KhachHang kh241;
    private int chiSoCu241;
    private int chiSoMoi241;
    private double soTien241;

    public BienLai() {
        kh241 = new KhachHang();
    }

    public void nhap241(Scanner sc) {
        System.out.println("Nhap thong tin khach hang:");
        kh241.nhap241(sc);

        System.out.print("Nhap chi so cu: ");
        chiSoCu241 = Integer.parseInt(sc.nextLine());

        System.out.print("Nhap chi so moi: ");
        chiSoMoi241 = Integer.parseInt(sc.nextLine());

        tinhTien241();
    }

    public void hienThi241() {
        kh241.hienThi241();
        System.out.println("Chi so cu: " + chiSoCu241);
        System.out.println("Chi so moi: " + chiSoMoi241);
        System.out.println("So tien phai tra: " + soTien241);
    }

    private void tinhTien241() {
        soTien241 = (chiSoMoi241 - chiSoCu241) * 750;
    }
}

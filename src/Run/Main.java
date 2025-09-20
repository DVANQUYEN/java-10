package Run;

import java.util.Scanner;
import Class.QuanLyBienLai;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        QuanLyBienLai qlbl241 = new QuanLyBienLai();

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Nhap danh sach bien lai");
            System.out.println("2. Hien thi danh sach bien lai");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");
            int chon241 = Integer.parseInt(sc.nextLine());

            switch (chon241) {
                case 1:
                    qlbl241.nhapDS241(sc);
                    break;
                case 2:
                    qlbl241.hienThiDS241();
                    break;
                case 0:
                    System.out.println("Thoat chuong trinh.");
                    sc.close();
                    return;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }
}

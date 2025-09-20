package Class;

import java.util.*;

public class QuanLyBienLai {
    private ArrayList<BienLai> dsBienLai241;

    public QuanLyBienLai() {
        dsBienLai241 = new ArrayList<>();
    }

    public void nhapDS241(Scanner sc) {
        System.out.print("Nhap so ho su dung dien: ");
        int n241 = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < n241; i++) {
            System.out.println("Nhap thong tin bien lai thu " + (i + 1));
            BienLai bl241 = new BienLai();
            bl241.nhap241(sc);
            dsBienLai241.add(bl241);
        }
    }

    public void hienThiDS241() {
        System.out.println("=== Danh sach bien lai ===");
        for (BienLai bl241 : dsBienLai241) {
            bl241.hienThi241();
            System.out.println("---------------------------");
        }
    }
}

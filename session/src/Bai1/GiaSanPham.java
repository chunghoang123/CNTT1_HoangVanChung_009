package Bai1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;

public class GiaSanPham {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<Double> sanPham = new ArrayList<>();

        System.out.print("Nhap so luong san pham N: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Loi: So san pham phai > 0");
            return;
        }

        for (int i = 1; i <= n; i++) {
            System.out.print("Nhap gia san pham thu " + i + ": ");
            sanPham.add(sc.nextDouble());
        }

        double tong = 0;
        int tang = 0;
        int giam = 0;

        for (int i = 0; i < sanPham.size(); i++) {

            double gia = sanPham.get(i);

            tong += gia;

            if (gia > 1000000) {
                tang++;
            }

            if (gia < 100000) {
                giam++;
            }
        }

        double trungBinh = tong / sanPham.size();

        Set<Double> set = new HashSet<>(sanPham);

        System.out.println("\n===== KET QUA =====");

        System.out.println("Tong gia tri hang hoa: " + tong);
        System.out.println("Gia trung binh: " + trungBinh);

        System.out.println("So san pham gia > 1.000.000: " + tang);
        System.out.println("So san pham gia < 100.000: " + giam);

        System.out.println("\nDanh sach gia sau khi loai bo trung:");
        for (Double gia : set) {
            System.out.println(gia);
        }

        System.out.println("\nSo muc gia khac nhau: " + set.size());
    }
}
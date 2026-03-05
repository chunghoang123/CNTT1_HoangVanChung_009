package Bai3;

import java.util.Scanner;
import java.util.Stack;

public class BieuThuc {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap bieu thuc: ");
        String bieuThuc = sc.nextLine();

        if(bieuThuc.trim().isEmpty()){
            System.out.println("Loi: Chuoi khong hop le");
            return;
        }

        Stack<Integer> nganXep = new Stack<>();

        int so = 0;
        char dau = '+';

        for(int i = 0; i < bieuThuc.length(); i++){

            char kyTu = bieuThuc.charAt(i);

            if(Character.isDigit(kyTu)){
                so = so * 10 + (kyTu - '0');
            }

            if(!Character.isDigit(kyTu) || i == bieuThuc.length() - 1){

                if(dau == '+'){
                    nganXep.push(so);
                }

                if(dau == '-'){
                    nganXep.push(-so);
                }

                dau = kyTu;
                so = 0;
            }
        }
        int ketQua = 0;

        while(!nganXep.isEmpty()){
            ketQua += nganXep.pop();
        }
        System.out.println("Gia tri cua bieu thuc: " + ketQua);
    }
}
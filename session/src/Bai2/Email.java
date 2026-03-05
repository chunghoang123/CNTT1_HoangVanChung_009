package Bai2;

import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;

public class Email {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Nhap danh sach email (cach nhau boi dau phay): ");
        String input = sc.nextLine();

        if(input.trim().isEmpty()){
            System.out.println("Loi: Chuoi khong hop le");
            return;
        }

        String[] emails = input.split(",");

        Map<Integer, String> map = new HashMap<>();

        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

        int tong = emails.length;
        int hopLe = 0;
        int khongHopLe = 0;
        int key = 1;

        for(String e : emails){

            e = e.trim();

            if(Pattern.matches(regex, e)){
                map.put(key++, e);
                hopLe++;
            }else{
                khongHopLe++;
            }
        }

        System.out.println("\n===== KET QUA =====");

        System.out.println("Tong so email nhap vao: " + tong);
        System.out.println("So email hop le: " + hopLe);
        System.out.println("So email khong hop le: " + khongHopLe);

        List<String> list = new ArrayList<>(map.values());
        Collections.sort(list);

        System.out.println("\nEmail duoc sap xep alphabet:");

        for(String e : list){
            System.out.println(e);
        }
    }
}
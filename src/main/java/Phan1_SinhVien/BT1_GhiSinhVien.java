/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Phan1_SinhVien;

/**
 *
 * @author Tai Smart PC
 */
import java.io.*;
import java.util.*;
public class BT1_GhiSinhVien {
    public static void main(String[] args) throws IOException {
        List<B0_SinhVien> ds = Arrays.asList(
            new B0_SinhVien("SV01", "Nguyen Van A", 9.0),
            new B0_SinhVien("SV02", "Le Thi B", 7.5),
            new B0_SinhVien("SV03", "Tran Van C", 8.2)
        );

        try (PrintWriter pw = new PrintWriter("sinhvien.txt")) {
            for (B0_SinhVien sv : ds) {
                pw.println(sv.toString());
            }
        }

        System.out.println("Đã ghi file sinhvien.txt");
    }
}

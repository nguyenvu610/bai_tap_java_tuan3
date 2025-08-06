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
public class BT4_SapXepSinhVien {
    public static void main(String[] args) throws IOException {
        List<B0_SinhVien> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("sinhvien.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                list.add(new B0_SinhVien(parts[0], parts[1], Double.parseDouble(parts[2])));
            }
        }

        list.sort((a, b) -> Double.compare(b.diemTB, a.diemTB));

        try (PrintWriter pw = new PrintWriter("sinhvien_sorted.txt")) {
            for (B0_SinhVien sv : list) {
                pw.println(sv.toString());
            }
        }

        System.out.println("Đã ghi file sinhvien_sorted.txt");
    }
}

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
public class BT2_DocSinhVien {
  public static void main(String[] args) throws IOException {
        List<B0_SinhVien> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("sinhvien.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                B0_SinhVien sv = new B0_SinhVien(parts[0], parts[1], Double.parseDouble(parts[2]));
                list.add(sv);
            }
        }

        System.out.println("== Danh sách sinh viên ==");
        for (B0_SinhVien sv : list) {
            System.out.println(sv.toString());
        }
    }  
}

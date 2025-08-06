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
public class BT3_LocSinhVien {
    public static void main(String[] args) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader("sinhvien.txt"))) {
            String line;
            System.out.println("== Sinh viên có điểm >= 8.0 ==");
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                double diemTB = Double.parseDouble(parts[2]);
                if (diemTB >= 8.0) {
                    System.out.println(line);
                }
            }
        }
    }
}

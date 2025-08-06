/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Phan2_NhanVien;

/**
 *
 * @author Tai Smart PC
 */
import java.io.*;
import java.util.*;
public class BT5_GhiNhanVien {
    public static void main(String[] args) throws IOException {
        List<B0_NhanVien> ds = Arrays.asList(
            new B0_NhanVien("NV01", "Nguyen Van D", 30),
            new B0_NhanVien("NV02", "Pham Thi E", 28),
            new B0_NhanVien("NV03", "Le Van F", 35)
        );

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("nhanvien.dat"))) {
            oos.writeObject(ds);
        }

        System.out.println("Đã ghi file nhanvien.dat");
    }
}

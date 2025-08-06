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
public class BT6_DocNhanVien {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        List<B0_NhanVien> list;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("nhanvien.dat"))) {
            list = (List<B0_NhanVien>) ois.readObject();
        }

        System.out.println("== Danh sách nhân viên từ file ==");
        for (B0_NhanVien nv : list) {
            System.out.println(nv.toString());
        }
    }
}

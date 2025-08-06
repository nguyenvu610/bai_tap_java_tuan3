/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Phan1_SinhVien;

/**
 *
 * @author Tai Smart PC
 */
public class B0_SinhVien {
    private String maSV;
    private String hoTen;
    double diemTB;

    public B0_SinhVien(String maSV, String hoTen, double diemTB) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.diemTB = diemTB;
    }

    @Override
    public String toString() {
        return maSV + ";" + hoTen + ";" + diemTB;
    }
}

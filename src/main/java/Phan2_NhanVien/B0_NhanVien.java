/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Phan2_NhanVien;

/**
 *
 * @author Tai Smart PC
 */
import java.io.Serializable;
public class B0_NhanVien implements Serializable {
    private String maNV;
    private String hoTen;
    private int tuoi;
    
    public B0_NhanVien (String maNV, String hoTen, int tuoi) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        this.tuoi = tuoi;
    }

    @Override
    public String toString() {
        return maNV + " - " + hoTen + " - " + tuoi;
    }
}

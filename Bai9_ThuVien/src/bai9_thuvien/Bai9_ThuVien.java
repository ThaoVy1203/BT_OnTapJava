/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai9_thuvien;

import ThuVien.QuanLy;
import java.util.Scanner;

/**
 *
 * @author User
 */
public class Bai9_ThuVien {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
		QuanLy ql = new QuanLy();
		ql.nhapDanhSach(sc);
		System.out.println("Danh sach sinh vien tra sach vao dau thang:");
		ql.hienThiDanhSachTraDauThang();
		sc.close();
    }
}

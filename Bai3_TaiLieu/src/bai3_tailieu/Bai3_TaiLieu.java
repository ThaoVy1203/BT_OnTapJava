/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai3_tailieu;

import TaiLieu.QLSach;
import java.util.Scanner;

/**
 *
 * @author User
 */
public class Bai3_TaiLieu {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
		QLSach qls = new QLSach();
		qls.nhapDanhSachTL(sc);
		System.out.print("\nNhap vao loai tai lieu can tim: ");
		String loai = sc.nextLine();
		qls.timLoaiTL(loai);
		System.out.print("\nNhap vao ma tai lieu can tim: ");
		String maTL = sc.nextLine();
		qls.timMaTL(maTL);
		sc.close();
    }
}

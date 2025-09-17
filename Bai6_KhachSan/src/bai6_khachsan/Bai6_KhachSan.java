/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai6_khachsan;

import KhachSan.KhachSan;
import java.util.Scanner;

/**
 *
 * @author User
 */
public class Bai6_KhachSan {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
		KhachSan ql = new KhachSan();
		ql.nhapDanhSach(sc);
		System.out.print("Nhap vao khach tro can tinh tien: ");
		int cccd = sc.nextInt();
		System.out.println("==> Tong tien la: " + ql.tinhTien(cccd));
		sc.close();
    } 
}

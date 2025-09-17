/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package KhachSan;

import java.util.ArrayList;
import java.util.Scanner;

public class KhachSan {
	private ArrayList<KhachTro> ds_349;

	public KhachSan() {
		ds_349 = new ArrayList<KhachTro>(10);
	}
	public void themKhachTro(KhachTro kt) {
		ds_349.add(kt);
	}
	public void nhapDanhSach(Scanner sc) {
		KhachTro khach;
		System.out.print("Nhap vao so luong khach: ");
		int n = sc.nextInt();
		sc.nextLine();
		System.out.println("Nhap vao thong tin khach tro:");
		for (int i = 0; i < n; i++) {
			System.out.println("Khach tro thu " + (i + 1) + " la:");
			khach = new KhachTro();
			khach.nhapThongTin(sc);
			themKhachTro(khach);
		}
	}
	public void hienThiDanhSach() {
		for (KhachTro khach : ds_349) {
			khach.hienThiThongTin();
		}
	}
	public double tinhTien(int CMND) {
		double tien = 0;
		for (KhachTro khach : ds_349) {
			if (khach.getCMND() == CMND) {
				tien = khach.getSoNgayTro() * khach.getGiaPhong();
			}
		}
		return tien;
	}
}

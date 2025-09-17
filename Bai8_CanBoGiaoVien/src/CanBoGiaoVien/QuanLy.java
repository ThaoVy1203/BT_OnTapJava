/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package CanBoGiaoVien;
import java.util.ArrayList;
import java.util.Scanner;
public class QuanLy {
	private ArrayList<CBGV> ds_349;
	public QuanLy() {
		ds_349 = new ArrayList<CBGV>(10);
	}
	public void themCBGV(CBGV canBo) {
		ds_349.add(canBo);
	}
	public void nhapDanhSach(Scanner sc) {
		CBGV canBo;
		System.out.print("Nhap vao so luong can bo: ");
		int n = sc.nextInt();
		sc.nextLine();
		System.out.println("Nhap vao danh sach:");
		for (int i = 0; i < n; i++) {
			System.out.println("Can bo thu " + (i + 1) + " la:");
			canBo = new CBGV();
			canBo.nhapThongTin(sc);
			themCBGV(canBo);
		}
	}
	public void hienThiDanhSach() {
		for (CBGV cb : ds_349) {
			cb.hienThiThongTin();
		}
	}
	public void timKiem(double luong) {
		for (CBGV cb : ds_349) {
			if (cb.getLuongThucLinh() >= luong) {
				cb.hienThiThongTin();
			}
		}
	}
}

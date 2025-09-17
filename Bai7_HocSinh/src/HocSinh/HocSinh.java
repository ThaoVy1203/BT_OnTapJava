/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package HocSinh;

import java.util.Scanner;

public class HocSinh extends Nguoi {
	private String lop_349;
	private String khoHoc_349;
	private String kyHoc_349;

	public HocSinh() {

	}
	public HocSinh(String hoTen, String lop, String khoaHoc, String kyHoc) {
		this.hoTen_349 = hoTen;
		this.lop_349 = lop;
		this.khoHoc_349 = khoaHoc;
		this.kyHoc_349 = kyHoc;
	}
	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);
		System.out.print("\tNhap lop: ");
		lop_349 = sc.nextLine();
		System.out.print("\tNhap khoa hoc: ");
		khoHoc_349 = sc.nextLine();
		System.out.print("\tNhap ky hoc: ");
		kyHoc_349 = sc.nextLine();
	}
	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tLop: " + lop_349);
		System.out.println("\tKhoa hoc: " + khoHoc_349);
		System.out.println("\tKy hoc: " + kyHoc_349);
	}
	public String getLop() {
		return lop_349;
	}
}

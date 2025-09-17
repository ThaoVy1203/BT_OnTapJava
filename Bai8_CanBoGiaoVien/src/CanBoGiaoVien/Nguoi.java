/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package CanBoGiaoVien;

import java.util.Scanner;

public class Nguoi {
	protected String hoTen_349;
	protected String ngaySinh_349;
	protected String queQuan_349;

	public Nguoi() {

	}
	public Nguoi(String hoTen_349, String ngaySinh_349, String queQuan_349) {
		this.hoTen_349 = hoTen_349;
		this.ngaySinh_349 = ngaySinh_349;
		this.queQuan_349 = queQuan_349;
	}
	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ho ten: ");
		hoTen_349 = sc.nextLine();
		System.out.print("\tNhap ngay sinh: ");
		ngaySinh_349 = sc.nextLine();
		System.out.print("\tNhap que quan: ");
		queQuan_349 = sc.nextLine();
	}
	public void hienThiThongTin() {
		System.out.println("\tHo ten: " + hoTen_349);
		System.out.println("\tNgay sinh: " + ngaySinh_349);
		System.out.println("\tQue quan: " + queQuan_349);
	}
}

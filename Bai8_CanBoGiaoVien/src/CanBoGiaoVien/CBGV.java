/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package CanBoGiaoVien;
import java.util.Scanner;
public class CBGV extends Nguoi {
	private double luongCung_349;
	private double thuong_349;
	private double phat_349;
	private double luongThucLinh_349;
	public CBGV() {
	}
	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);
		System.out.print("\tNhap luong cung: ");
		luongCung_349 = sc.nextDouble();
		sc.nextLine();
		System.out.print("\tNhap thuong_349: ");
		thuong_349 = sc.nextDouble();
		sc.nextLine();
		System.out.print("\tNhap phat_349: ");
		phat_349 = sc.nextDouble();
		sc.nextLine();
		luongThucLinh_349 = luongCung_349 + thuong_349 - phat_349;
	}
	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tLuong cung: " + luongCung_349);
		System.out.println("\tThuong: " + thuong_349);
		System.out.println("\tPhat: " + phat_349);
		System.out.println("\tLuong thuc linh: " + luongThucLinh_349);
	}
	public double getLuongThucLinh() {
		return luongThucLinh_349;
	}
}

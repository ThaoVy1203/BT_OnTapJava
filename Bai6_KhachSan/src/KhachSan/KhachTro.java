/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package KhachSan;

import java.util.Scanner;

public class KhachTro extends Nguoi {
	private int soNgayTro_349;
	private String loaiPhong_349;
	private double giaPhong_349;

	public KhachTro() {

	}
	public KhachTro(String hoTen, int CCCD, int soNgayTro, String loaiPhong, double giaPhong) {
		this.hoTen_349 = hoTen;
		this.CCCD_349 = CCCD;
		this.soNgayTro_349 = soNgayTro;
		this.loaiPhong_349 = loaiPhong;
		this.giaPhong_349 = giaPhong;
	}
	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);

		System.out.print("\tNhap so ngay tro: ");
		soNgayTro_349 = sc.nextInt();
		sc.nextLine();
		System.out.print("\tNhap loai phong: ");
		loaiPhong_349 = sc.nextLine();
		System.out.print("\tNhap gia phong: ");
		giaPhong_349 = sc.nextDouble();
		sc.nextLine();
	}
	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tSo ngay tro: " + soNgayTro_349);
		System.out.println("\tLoai phong: " + loaiPhong_349);
		System.out.println("\tGia phong: " + giaPhong_349);
	}
	public int getSoNgayTro() {
		return soNgayTro_349;
	}
	public double getGiaPhong() {
		return giaPhong_349;
	}
}

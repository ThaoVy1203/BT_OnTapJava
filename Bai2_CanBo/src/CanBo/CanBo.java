/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CanBo;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class CanBo {
	private String hoTen_349;
	private String ngaySinh_349;
	private String gioiTinh_349;
	private String diaChi_349;

	public CanBo() {
	}
	public CanBo(String hoten, String ngaySinh, String gioiTinh, String diaChi) {
		this.hoTen_349 = hoten;
		this.ngaySinh_349 = ngaySinh;
		this.gioiTinh_349 = gioiTinh;
		this.diaChi_349 = diaChi;
	}
	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ho ten: ");
		hoTen_349 = sc.nextLine();
		System.out.print("\tNhap ngay sinh (dd/MM/yyyy): ");
		ngaySinh_349 = sc.nextLine();
		System.out.print("\tNhap gioi tinh: ");
		gioiTinh_349 = sc.nextLine();
		System.out.print("\tNhap dia chi: ");
		diaChi_349 = sc.nextLine();
	}
	public void hienThiThongTin() {
		System.out.println("\tHo ten: " + hoTen_349);
		System.out.println("\tNgay sinh: " + ngaySinh_349);
		System.out.println("\tGioi tinh: " + gioiTinh_349);
		System.out.println("\tDia chi: " + diaChi_349);
	}
	public String getHoTen() {
		return this.hoTen_349;
	}

}

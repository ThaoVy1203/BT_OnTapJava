/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TuyenSinh;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class ThiSinh {
	private int soBD_349;
	private String hoTen_349;
	private String diaChi_349;
	private String dienUuTien_349;
	public ThiSinh() {

	}
	public ThiSinh(int soBD, String hoTen, String diaChi, String dienUuTien) {
		this.soBD_349 = soBD;
		this.hoTen_349 = hoTen;
		this.diaChi_349 = diaChi;
		this.dienUuTien_349 = dienUuTien;
	}
	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap so bao danh: ");
		soBD_349 = sc.nextInt();
		sc.nextLine();
		System.out.print("\tNhap ho ten: ");
		hoTen_349 = sc.nextLine();
		System.out.print("\tNhap dia chi: ");
		diaChi_349 = sc.nextLine();
		System.out.print("\tNhap dien uu tien: ");
		dienUuTien_349 = sc.nextLine();
	}
	public void hienThiThongTin() {
		System.out.println("\tSo bao danh: " + soBD_349);
		System.out.println("\tHo ten: " + hoTen_349);
		System.out.println("\tDia chi: " + diaChi_349);
		System.out.println("\tDien uu tien: " + dienUuTien_349);
	}
	public int getSoBD() {
		return soBD_349;
	}
}

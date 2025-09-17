/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ThuVien;
import java.util.Scanner;
public class SinhVien {
	protected String hoTen_349;
	protected String maSV_349;
	protected String ngaySinh_349;
	protected String lop_349;
	public SinhVien() {
	}
	public SinhVien(String hoTen, String maSV, String ngaySinh, String lop) {
		this.hoTen_349 = hoTen;
		this.maSV_349 = maSV;
		this.ngaySinh_349 = ngaySinh;
		this.lop_349 = lop;
	}
	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ho ten: ");
		hoTen_349 = sc.nextLine();
		System.out.print("\tNhap ma sinh vien: ");
		maSV_349 = sc.nextLine();
		System.out.print("\tNhap ngay sinh: ");
		ngaySinh_349 = sc.nextLine();
		System.out.print("\tNhap lop: ");
		lop_349 = sc.nextLine();
	}
	public void hienThiThongTin() {
		System.out.println("\tHo ten: " + hoTen_349);
		System.out.println("\tNgay sinh: " + ngaySinh_349);
		System.out.println("\tMa sinh vien: " + maSV_349);
		System.out.println("\tLop: " + lop_349);
	}
}

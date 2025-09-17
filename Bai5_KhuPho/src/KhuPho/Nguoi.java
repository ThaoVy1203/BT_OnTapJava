/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package KhuPho;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Nguoi {
	private String hoTen_349;
	private Date ngaySinh_349;
	private String ngheNghiep_349;

	public Nguoi() {

	}
	public Nguoi(String hoTen, Date ngaySinh, String ngheNghiep) {
		this.hoTen_349 = hoTen;
		this.ngaySinh_349 = ngaySinh;
		this.ngheNghiep_349 = ngheNghiep;
	}
	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ho ten: ");
		hoTen_349 = sc.nextLine();
		System.out.print("\tNhap ngay sinh: ");
		String strDate = sc.nextLine();
		ngaySinh_349 = strToDate(strDate);
		System.out.print("\tNhap nghe nghiep: ");
		ngheNghiep_349 = sc.nextLine();
	}
	private Date strToDate(String strDate) {
		Date date = null;

		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

		try {
			date = sdf.parse(strDate);
		} catch (ParseException e) {
			System.out.println("Loi dinh dang ngay thang!");
		}

		return date;
	}
	public void hienThiThongTin() {
		System.out.println("\tHo ten: " + hoTen_349);
		System.out.println("\tNgay sinh: " + dateToString(ngaySinh_349));
		System.out.println("\tNghe nghiep: " + ngheNghiep_349);
	}
	private String dateToString(Date date) {
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

		String strDate = sdf.format(date);

		return strDate;
	}
	public Date getNgaySinh() {
		return ngaySinh_349;
	}
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package KhachSan;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Nguoi {
	protected String hoTen_349;
	protected Date ngaySinh_349;
	protected int CCCD_349;

	public Nguoi() {

	}
	public Nguoi(String hoTen, Date ngaySinh, int CMND) {
		this.hoTen_349 = hoTen;
		this.ngaySinh_349 = ngaySinh;
		this.CCCD_349 = CMND;
	}
	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ho ten: ");
		hoTen_349 = sc.nextLine();
		System.out.print("\tNhap ngay sinh: ");
		String strDate = sc.nextLine();
		ngaySinh_349 = strToDate(strDate);
		System.out.print("\tNhap CCCD: ");
		CCCD_349 = sc.nextInt();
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
		System.out.println("\tNgay sinh: " + ngaySinh_349);
		System.out.println("\tCCCD: " + CCCD_349);
	}
	public int getCMND() {
		return CCCD_349;
	}
}

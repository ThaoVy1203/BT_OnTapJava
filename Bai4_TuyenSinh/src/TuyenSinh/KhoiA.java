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
public class KhoiA extends ThiSinh{
	private String mon1_349;
	private String mon2_349;
	private String mon3_349;
	public KhoiA() {

	}
	public KhoiA(String mon1, String mon2, String mon3) {
		this.mon1_349 = mon1;
		this.mon2_349 = mon2;
		this.mon3_349 = mon3;
	}
	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);
		System.out.print("\tNhap mon 1: ");
		mon1_349 = sc.nextLine();
		System.out.print("\tNhap mon 2: ");
		mon2_349 = sc.nextLine();
		System.out.print("\tNhap mon 3: ");
		mon3_349 = sc.nextLine();
	}
	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tTo hop mon thi: " + mon1_349 + " - " + mon2_349 + " - " + mon3_349);
	}
}

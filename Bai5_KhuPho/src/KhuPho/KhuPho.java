/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package KhuPho;

import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class KhuPho {
	private ArrayList<HoDan> dshd_349;

	public KhuPho() {
		dshd_349 = new ArrayList<HoDan>(10);
	}
	public void themHoDan(HoDan hoDan) {
		dshd_349.add(hoDan);
	}
	public void nhapDanhSach(Scanner sc) {
		HoDan hoDan;
		System.out.print("Nhap vao so ho dan: ");
		int soHoDan = sc.nextInt();
		sc.nextLine();
		System.out.println("Nhap vao thong tin cho tung ho dan:");
		for (int i = 0; i < soHoDan; i++) {
			System.out.println("Ho dan thu " + (i + 1) + " la:");
			hoDan = new HoDan();
			hoDan.nhapThongTin(sc);
			themHoDan(hoDan);
		}
	}
	public void hienThiDanhSach() {
		int n = dshd_349.size();
		for (int i = 0; i < n; i++) {
			System.out.println("Ho dan thu " + (i + 1) + " la:");
			dshd_349.get(i).hienThiThongTin();
		}
	}
	public void timKiemThongTin() {
    Date now = new Date();
    int namHienTai = now.getYear() + 1900;
    Nguoi[] dstv = null;
    for (HoDan hoDan : dshd_349) {
        dstv = hoDan.getList();
        for (int i = 0; i < hoDan.getSoNguoi(); i++) {
            int tuoi = namHienTai - (dstv[i].getNgaySinh().getYear() + 1900);
            if (tuoi == 20) {
                System.out.println("==> Tim thay nguoi 20 tuoi trong ho dan:");
                hoDan.hienThiThongTin();
                break; // in 1 lần cho mỗi hộ dân, không cần lặp tiếp
            }
        }
    }
}

}

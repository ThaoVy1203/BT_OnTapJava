/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package HocSinh;

import java.util.ArrayList;
import java.util.Scanner;

public class QLHS {
	private ArrayList<HocSinh> dshs_349;

	public QLHS() {
		dshs_349 = new ArrayList<HocSinh>(10);
	}
	public void themHS(HocSinh hs) {
		dshs_349.add(hs);
	}
	public void nhapDanhSachHS(Scanner sc) {
		HocSinh hs;
		System.out.print("Nhap vao so luong hoc sinh: ");
		int n = sc.nextInt();
		System.out.println("Nhap thong tin cho hoc sinh trong danh sach:");
		for (int i = 0; i < n; i++) {
			System.out.println("\tHoc sinh thu " + (i + 1) + " la:");
			hs = new HocSinh();
			hs.nhapThongTin(sc);
			themHS(hs);
		}
	}
	public void hienThiDanhSach() {
		int n = dshs_349.size();
		for (int i = 0; i < n; i++) {
			System.out.println("\tHoc sinh thu " + (i + 1) + " la:");
			dshs_349.get(i).hienThiThongTin();
		}
	}
        public void timKiemThongTin(int nam, String que) {
            for (HocSinh hs : dshs_349) {
            int year = hs.getNgaySinh().getYear() + 1900;
            if (year == nam && que.equals(hs.getQueQuan())) {
                hs.hienThiThongTin();
            }
        }
    }
	public void timKiemThongTin(String lop) {
		for (HocSinh hs : dshs_349) {
			if (lop.equals(hs.getLop())) {
				hs.hienThiThongTin();
			}
		}
	}
}

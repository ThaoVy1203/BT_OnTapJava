/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TuyenSinh;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author User
 */
public class TuyenSinh {
	private ArrayList<ThiSinh> dsts_349;

        public TuyenSinh() {
		dsts_349 = new ArrayList<ThiSinh>(10);
	}
	public void themThiSinh(ThiSinh ts) {
		dsts_349.add(ts);
	}
	public void nhapDanhSach(Scanner sc) {
		ThiSinh ts;
		int chon;

		System.out.print("Nhap vao so luong thi sinh: ");
		int n = sc.nextInt();
		sc.nextLine();

		for (int i = 0; i < n; i++) {
			System.out.println("Thi sinh thuoc khoi nao (1-KhoiA; 2-KhoiB; 3-KhoiC): ");
			chon = sc.nextInt();

			switch (chon) {
			case 1:
				ts = new KhoiA("Toan", "Ly", "Hoa");
				break;
			case 2:
				ts = new KhoiB("Toan", "Hoa", "Sinh");
				break;
			case 3:
				ts = new KhoiC("Van", "Su", "Dia");
				break;
			default:
				ts = new KhoiA("Toan", "Ly", "Hoa");
				break;
			}

			ts.nhapThongTin(sc);
			themThiSinh(ts);
		}
	}
	public void hienThiDanhSach() {
		int n = dsts_349.size();
		for (int i = 0; i < n; i++) {
			System.out.println("Thi sinh thu " + (i + 1) + " la:");
			dsts_349.get(i).hienThiThongTin();
		}
	}
	public void timKiemThiSinh(int soBaoDanh) {
		for (ThiSinh ts : dsts_349) {
			if (ts.getSoBD() == soBaoDanh) {
				ts.hienThiThongTin();
			}
		}
	}
}

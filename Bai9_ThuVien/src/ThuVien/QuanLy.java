/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ThuVien;
import java.util.ArrayList;
import java.util.Scanner;
public class QuanLy {
	private ArrayList<TheMuon> ds_349;

	public QuanLy() {
		ds_349 = new ArrayList<TheMuon>(10);
	}
	public void themTheMuon(TheMuon theMuon) {
		ds_349.add(theMuon);
	}
	public void nhapDanhSach(Scanner sc) {
		TheMuon theMuon;
		System.out.print("Nhap vao so luong the muon: ");
		int n = sc.nextInt();
		sc.nextLine();
		System.out.println("Nhap vao danh sach:");
		for (int i = 0; i < n; i++) {
			System.out.println("The muon thu " + (i + 1) + " la:");
			theMuon = new TheMuon();
			theMuon.nhapThongTin(sc);
			themTheMuon(theMuon);
		}
	}
	public void hienThiDanhSachTraDauThang() {
        for (TheMuon the : ds_349) {
            int day = the.getHanTra().getDate();
            if (day >= 1 && day <= 5) { // trả từ ngày 1 đến ngày 5
                the.hienThiThongTin();
            }
        }
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ThuVien;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
public class TheMuon extends SinhVien {
	private int soMuon_349;
	private Date ngayMuon_349;
	private Date hanTra_349;
	private String soHieu_349;
	public TheMuon() {
	}
	public TheMuon(int soMuon, Date ngayMuon, String soHieu) {
		this.soMuon_349 = soMuon;
		this.ngayMuon_349 = ngayMuon;
		this.soHieu_349 = soHieu;
	}
	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);
		System.out.print("\tNhap so muon: ");
		soMuon_349 = sc.nextInt();
		sc.nextLine();
		System.out.print("\tNhap ngay muon: ");
		String strNgayMuon = sc.nextLine();
		ngayMuon_349 = strToDate(strNgayMuon);
		String strNgayTra = "03/06/2025";
		hanTra_349 = strToDate(strNgayTra);
		System.out.println("\tNhap so hieu: ");
		soHieu_349 = sc.nextLine();
	}
	private Date strToDate(String strNgayMuon) {
		Date date = null;
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		try {
			date = sdf.parse(strNgayMuon);
		} catch (ParseException e) {
			System.out.println("Loi dinh dang ngay thang!");
		}
		return date;
	}
	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tSo phieu muon: " + soMuon_349);
		System.out.println("\tNgay muon: " + ngayMuon_349);
		System.out.println("\tHan tra: " + hanTra_349);
		System.out.println("\tSo hieu: " + soHieu_349);
	}
	public Date getHanTra() {
		return hanTra_349;
	}
}

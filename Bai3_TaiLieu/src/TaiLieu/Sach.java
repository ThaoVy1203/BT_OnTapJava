/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TaiLieu;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class Sach extends TaiLieu{
    private String tacGia_349;
    private int soTrang_349;

    public Sach() {
    }
    public Sach(String maTaiLieu, String tenNXB, int soBanPhatHanh, String tacGia, int soTrang) {
        super(maTaiLieu, tenNXB, soBanPhatHanh);
        this.tacGia_349 = tacGia;
        this.soTrang_349 = soTrang;
    }
    public void nhapThongTin(Scanner sc) {
        super.nhapThongTin(sc);
        System.out.print("\tNhap tac gia: ");
        tacGia_349 = sc.nextLine();
        System.out.print("\tNhap so trang: ");
        soTrang_349 = sc.nextInt();
        sc.nextLine();
    }
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("\ttac gia: " + tacGia_349);
        System.out.println("\tSo trang: " + soTrang_349);
    }
}

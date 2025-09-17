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
public class TaiLieu {
    private String maTaiLieu_349;
    private String tenNXB_349;
    private int soBanPhatHanh_349;
    public TaiLieu() {
    }
    public TaiLieu(String maTaiLieu, String tenNXB, int soBanPhatHanh) {
        this.maTaiLieu_349 = maTaiLieu;
        this.tenNXB_349 = tenNXB;
        this.soBanPhatHanh_349 = soBanPhatHanh;
    }
    public void nhapThongTin(Scanner sc) {
        System.out.print("\tNhap ma tai lieu: ");
        maTaiLieu_349 = sc.nextLine();
        System.out.print("\tNhap ten nha xuat ban: ");
        tenNXB_349 = sc.nextLine();
        System.out.print("\tNhap so ban phat hanh: ");
        soBanPhatHanh_349 = sc.nextInt();
        sc.nextLine();
    }
    public void hienThiThongTin() {
        System.out.println("\tMa tai lieu: " + maTaiLieu_349);
        System.out.println("\tTen nha xuat ban: " + tenNXB_349);
        System.out.println("\tSo ban phat hanh: " + soBanPhatHanh_349);
    }
    public String getMaTaiLieu() {
        return maTaiLieu_349;
    }
}

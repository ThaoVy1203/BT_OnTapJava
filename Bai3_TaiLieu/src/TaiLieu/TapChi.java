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
public class TapChi extends TaiLieu{
    private int soPhatHanh_349;
    private int thangPhatHanh_349;
    public TapChi() {
    
    }
    public TapChi(String maTaiLieu, String tenNXB, int soBanPhatHanh, int soPhatHanh, int thangPhatHanh) {
        super(maTaiLieu, tenNXB, soBanPhatHanh);
        this.soPhatHanh_349 = soBanPhatHanh;
        this.thangPhatHanh_349 = thangPhatHanh;
    }

    public void nhapThongTin(Scanner sc) {
        super.nhapThongTin(sc);
        System.out.print("\tNhap so phat hanh: ");
        soPhatHanh_349 = sc.nextInt();
        System.out.print("\tNhap thang phat hanh: ");
        thangPhatHanh_349 = sc.nextInt();
        sc.nextLine();
    }
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("\tSo phat hanh: " + soPhatHanh_349);
        System.out.println("\tThang phat hanh: " + thangPhatHanh_349);
    }
}

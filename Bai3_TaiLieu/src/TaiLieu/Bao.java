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
public class Bao extends TaiLieu{
    private String ngayPhatHanh_349;
    public Bao() {
        
    }
    public Bao(String maTaiLieu, String tenNXB, int soBanPhatHanh, String ngayPhatHanh) {
        super(maTaiLieu, tenNXB, soBanPhatHanh);
        this.ngayPhatHanh_349 = ngayPhatHanh;
    }
    public void nhapThongTin(Scanner sc) {
        super.nhapThongTin(sc);
        System.out.print("\tNhap ngay phat hanh: ");
        ngayPhatHanh_349 = sc.nextLine();
    }
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("\tNgay phat hanh: " + ngayPhatHanh_349);
    }
}

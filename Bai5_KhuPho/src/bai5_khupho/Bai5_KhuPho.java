/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai5_khupho;

import KhuPho.KhuPho;
import java.util.Scanner;

/**
 *
 * @author User
 */
public class Bai5_KhuPho {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
		KhuPho qlkp = new KhuPho();
		qlkp.nhapDanhSach(sc);
		System.out.println("Danh sach ho dan co nguoi 20 tuoi la:");
		qlkp.timKiemThongTin();

    }
}

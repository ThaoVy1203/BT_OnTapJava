/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai7_hocsinh;

import HocSinh.QLHS;
import java.util.Scanner;

/**
 *
 * @author User
 */
public class Bai7_HocSinh {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);		
		QLHS list=new QLHS();		
		list.nhapDanhSachHS(sc);		
		System.out.print("Nhung hoc sinh sinh nam 2005 va que Hue la:");
		list.timKiemThongTin(2005, "Hue");		
		System.out.println("Nhung hoc sinh hoc lop 10A1 la:");
		list.timKiemThongTin("12B9");		
		sc.close();
    }   
}

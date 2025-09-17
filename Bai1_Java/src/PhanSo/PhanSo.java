/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PhanSo;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class PhanSo {
    private int tuSo_349;
    private int mauSo_349;
    
    public PhanSo(){
    tuSo_349 = 0;
    mauSo_349 = 1;
    }
    public PhanSo(int tuSo, int mauSo){
    this.tuSo_349 = tuSo;
    this.mauSo_349 = mauSo;
    }
    public void nhapPS(Scanner sc){
        int a;
        int b;
        do {            
            System.out.println("\nNhap vao tu so: ");
            a = sc.nextInt();
            System.out.println("\nNhap vao mau so: ");
            b = sc.nextInt();
            if(b==0){
                System.out.println("Mau so khong duoc bang 0. Hay nhap lai!");
            }
            else{
                tuSo_349 = a;
                mauSo_349 = b;
            }
        } while (b==0);
    }
    public void hienThiPS(){
        if (tuSo_349*mauSo_349<0) {
            System.out.println("\n-"+Math.abs(tuSo_349)+"/"+Math.abs(mauSo_349));
        }
        else{
            System.out.println("\n "+Math.abs(tuSo_349)+"/"+Math.abs(mauSo_349));
        }
    }
    public PhanSo congPS(PhanSo ps2){
        int a = tuSo_349*ps2.mauSo_349+ps2.tuSo_349*mauSo_349;
        int b = mauSo_349*ps2.mauSo_349;
        return new PhanSo(a,b);
    }
    public PhanSo nhanPS(PhanSo ps2){
        int a = tuSo_349*ps2.tuSo_349;
        int b = mauSo_349*ps2.mauSo_349;
        return new PhanSo(a,b);
    }
    public PhanSo chiaPS(PhanSo ps2){
        int a = tuSo_349*ps2.mauSo_349;
        int b = mauSo_349*ps2.tuSo_349;
        return new PhanSo(a,b);
    }
    private int timUSCLN(int a, int b){
        int r=a%b;
        while (r!=0) {            
            a=b;
            b=r;
            r=a%b;
        }
        return b;
    }
    public boolean kiemTraToiGian(){
        if(timUSCLN(tuSo_349, mauSo_349)==1){
            return true;
        }
        return false;
    }
    public void toiGianPS(){
        int x = timUSCLN(tuSo_349, mauSo_349);
        tuSo_349/=x;
        mauSo_349/=x;
    }
}

import java.util.Scanner;
 public class Soal2 {
     double hitungLuas(double p, double l) {
         return p * l;
     }
     
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         
         System.out.print("Masukkan panjang: ");
         double panjang = input.nextDouble();
         
         System.out.print("Masukkan lebar: ");
         double lebar = input.nextDouble();
         
         LuasPersegiPanjang obj = new LuasPersegiPanjang();
         double hasil = obj.hitungLuas(panjang, lebar);
         System.out.println("Luas persegi panjang = " + hasil);
     }
 }
